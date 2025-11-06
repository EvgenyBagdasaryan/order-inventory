package org.dias.orderinventory.spec;

import org.springframework.data.jpa.domain.Specification;
import java.math.BigDecimal;
import org.dias.orderinventory.domain.Order;
import org.dias.orderinventory.domain.OrderStatus;

public class OrderSpecifications {
    public static Specification<Order> hasStatus(OrderStatus s) {
        return (r, q, cb) -> s == null ? null : cb.equal(r.get("status"), s);
    }
    public static Specification<Order> totalBetween(BigDecimal min, BigDecimal max) {
        return (r, q, cb) -> {
            if (min == null && max == null) return null;
            if (min != null && max != null) return cb.between(r.get("total"), min, max);
            return min != null ? cb.ge(r.get("total"), min) : cb.le(r.get("total"), max);
        };
    }
    public static Specification<Order> customerPhoneLike(String phone) {
        return (r, q, cb) -> phone == null ? null :
                cb.like(cb.lower(r.join("customer").get("phone")), "%" + phone.toLowerCase() + "%");
    }
}
