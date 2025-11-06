package org.dias.orderinventory.web.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.dias.orderinventory.domain.Order;
import org.dias.orderinventory.domain.OrderStatus;
import org.dias.orderinventory.repo.CustomerRepository;
import org.dias.orderinventory.repo.OrderRepository;
import org.dias.orderinventory.repo.ProductRepository;
import org.dias.orderinventory.service.OrderService;
import org.dias.orderinventory.spec.OrderSpecifications;
import org.dias.orderinventory.web.dto.OrderDto;
import org.dias.orderinventory.web.dto.OrderView;
import org.dias.orderinventory.web.mapper.OrderMapper;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigDecimal;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
@Validated
public class OrderController {
    private final OrderRepository orderRepo;
    private final ProductRepository productRepo;
    private final CustomerRepository customerRepo;

    private final OrderService orderService;
    private final OrderMapper orderViewMapper;

    @GetMapping
    public Page<OrderView> search(@RequestParam(required = false) OrderStatus status,
                              @RequestParam(required = false) BigDecimal minTotal,
                              @RequestParam(required = false) BigDecimal maxTotal,
                              @RequestParam(required = false) String phone,
                              @PageableDefault(size = 20) Pageable pageable) {
        return orderService.search(status, minTotal, maxTotal, phone, pageable);
    }

    @PostMapping
    public ResponseEntity<OrderView> create(@Valid @RequestBody OrderDto dto,
                                            @RequestParam Long customerId) {
        var saved = orderService.create(dto, customerId);
        return ResponseEntity.status(HttpStatus.CREATED).body(orderViewMapper.toView(saved));
    }
}