package org.dias.orderinventory.web.dto;

import java.math.BigDecimal;

public record OrderItemView(Long productId,
                            String product,
                            int qty,
                            BigDecimal price) {}