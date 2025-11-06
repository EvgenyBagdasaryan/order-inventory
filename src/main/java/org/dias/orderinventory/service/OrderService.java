package org.dias.orderinventory.service;

import lombok.RequiredArgsConstructor;
import org.dias.orderinventory.domain.*;
import org.dias.orderinventory.repo.CustomerRepository;
import org.dias.orderinventory.repo.OrderRepository;
import org.dias.orderinventory.repo.ProductRepository;
import org.dias.orderinventory.spec.OrderSpecifications;
import org.dias.orderinventory.web.dto.OrderView;
import org.dias.orderinventory.web.mapper.OrderMapper;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.*;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final OrderRepository orders;
    private final ProductRepository products;
    private final CustomerRepository customers;
    private final OrderMapper orderViewMapper;

    @Transactional
    public Order create(org.dias.orderinventory.web.dto.OrderDto dto, Long customerId) {
        var customer = customers.findById(customerId).orElseThrow();

        var order = Order.builder()
                .customer(customer)
                .status(OrderStatus.NEW)
                .total(dto.total())
                .createdAt(Instant.now())
                .build();

        Map<Long, Integer> deltas = new HashMap<>();
        var items = new ArrayList<OrderItem>();

        for (var it : dto.items()) {
            var p = products.findById(it.productId()).orElseThrow();
            deltas.merge(p.getId(), it.qty(), Integer::sum);

            items.add(OrderItem.builder()
                    .order(order)
                    .product(p)
                    .qty(it.qty())
                    .price(it.price())
                    .build());
        }
        order.setItems(items);

        int updated = products.decreaseStockBatch(deltas);
        if (updated != deltas.size()) {
            // если кто-то параллельно поменял остатки
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Stock changed, retry");
        }

        return orders.save(order);
    }

    @Transactional(readOnly = true)
    public Page<OrderView> search(OrderStatus status, BigDecimal min, BigDecimal max,
                                  String phone, Pageable pageable) {
        var spec = Specification.where(OrderSpecifications.hasStatus(status))
                .and(OrderSpecifications.totalBetween(min, max))
                .and(OrderSpecifications.customerPhoneLike(phone));
        return orders.findAll(spec, pageable)
                .map(orderViewMapper::toView);
    }
}