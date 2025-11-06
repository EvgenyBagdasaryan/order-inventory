package org.dias.orderinventory.web.dto;

import org.dias.orderinventory.domain.OrderStatus;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;

public record OrderView(Long id,
                        CustomerView customer,
                        BigDecimal total,
                        OrderStatus status,
                        Instant createdAt,
                        List<OrderItemView> items) {}