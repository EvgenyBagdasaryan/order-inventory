package org.dias.orderinventory.web.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import org.dias.orderinventory.validation.ConsistentOrderTotal;
import org.dias.orderinventory.validation.PositiveMoney;
import org.dias.orderinventory.validation.StockAvailable;

import java.math.BigDecimal;
import java.util.List;

@ConsistentOrderTotal
@StockAvailable
public record OrderDto(
        @NotEmpty List<@Valid OrderItemDto> items,
        @NotNull @PositiveMoney BigDecimal total) { }