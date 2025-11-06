package org.dias.orderinventory.validation;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import java.math.BigDecimal;

public class PositiveMoneyValidator implements ConstraintValidator<PositiveMoney, BigDecimal> {
    @Override
    public boolean isValid(BigDecimal v, ConstraintValidatorContext c) {
        return v != null && v.scale() <= 2 && v.signum() > 0;
    }
}