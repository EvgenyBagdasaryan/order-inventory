package org.dias.orderinventory.validation;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import java.math.BigDecimal;
import org.dias.orderinventory.web.dto.OrderDto;

public class ConsistentOrderTotalValidator implements ConstraintValidator<ConsistentOrderTotal, OrderDto> {

    @Override
    public boolean isValid(OrderDto dto, ConstraintValidatorContext ctx) {
        if (dto == null || dto.items() == null) return true; // пустое не валидируем
        BigDecimal sum = dto.items().stream()
                .map(i -> i.price().multiply(BigDecimal.valueOf(i.qty())))
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        return sum.compareTo(dto.total()) == 0;
    }
}