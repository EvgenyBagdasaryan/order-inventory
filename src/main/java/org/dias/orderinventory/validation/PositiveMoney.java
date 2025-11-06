package org.dias.orderinventory.validation;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;
import java.lang.annotation.*;
import static java.lang.annotation.ElementType.FIELD;
import static java.lang.annotation.RetentionPolicy.RUNTIME;

@Documented
@Target(FIELD)
@Retention(RUNTIME)
@Constraint(validatedBy = PositiveMoneyValidator.class)
public @interface PositiveMoney {
    String message() default "{price.positive}";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
}