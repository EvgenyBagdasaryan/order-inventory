package org.dias.orderinventory.web.mapper;

import org.dias.orderinventory.domain.Order;
import org.dias.orderinventory.web.dto.*;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class OrderMapper {

    public OrderView toView(Order o) {
        var c = o.getCustomer();
        var customer = new CustomerView(c.getId(), c.getName(), c.getPhone());
        List<OrderItemView> items = o.getItems().stream()
                .map(i -> new OrderItemView(
                        i.getProduct().getId(),
                        i.getProduct().getName(),
                        i.getQty(),
                        i.getPrice()))
                .toList();
        return new OrderView(o.getId(), customer, o.getTotal(), o.getStatus(), o.getCreatedAt(), items);
    }
}