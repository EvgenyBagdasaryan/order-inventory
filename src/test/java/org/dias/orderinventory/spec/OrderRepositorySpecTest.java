package org.dias.orderinventory.spec;

import org.dias.orderinventory.domain.*;
import org.dias.orderinventory.it.PostgresBackedJpaTest;
import org.dias.orderinventory.repo.*;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.data.jpa.domain.Specification;

import java.math.BigDecimal;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest(properties = {
        "spring.liquibase.enabled=false",
        "spring.jpa.hibernate.ddl-auto=create-drop"
})
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
class OrderRepositorySpecTest extends PostgresBackedJpaTest {

    @Autowired OrderRepository orders;
    @Autowired CustomerRepository customers;

    @Test
    void filtersCombine_status_total_phone() {
        var vasya = customers.save(Customer.builder().name("Vasya").phone("+7-900-111-22-33").build());
        var petya = customers.save(Customer.builder().name("Petya").phone("+7-999-555-66-77").build());

        orders.save(Order.builder().customer(vasya).status(OrderStatus.NEW).total(new BigDecimal("150.00")).build());
        orders.save(Order.builder().customer(vasya).status(OrderStatus.PAID).total(new BigDecimal("900.00")).build());
        orders.save(Order.builder().customer(petya).status(OrderStatus.PAID).total(new BigDecimal("200.00")).build());

        var spec = Specification
                .where(OrderSpecifications.hasStatus(OrderStatus.PAID))
                .and(OrderSpecifications.totalBetween(new BigDecimal("100"), new BigDecimal("500")))
                .and(OrderSpecifications.customerPhoneLike("900-111"));

        var result = orders.findAll(spec);
        assertThat(result)
                .extracting(Order::getTotal)
                .containsExactly(new BigDecimal("900.00")); // попал только заказ Васи 900.00
    }
}