package org.dias.orderinventory.validation;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;
import java.lang.annotation.Documented;
import java.lang.annotation.Retention;
import java.lang.annotation.Target;

import static java.lang.annotation.ElementType.TYPE;
import static java.lang.annotation.RetentionPolicy.RUNTIME;

@Documented
@Target(TYPE)
@Retention(RUNTIME)
@Constraint(validatedBy = ConsistentOrderTotalValidator.class)
public @interface ConsistentOrderTotal {
    String message() default "{order.total.mismatch}";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
}