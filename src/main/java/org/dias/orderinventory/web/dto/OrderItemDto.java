package org.dias.orderinventory.web.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import org.dias.orderinventory.validation.PositiveMoney;

import java.math.BigDecimal;

public record OrderItemDto(
        @NotNull Long productId,
        @Min(1) int qty,
        @NotNull @PositiveMoney BigDecimal price) { }