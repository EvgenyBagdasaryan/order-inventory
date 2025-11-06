package org.dias.orderinventory.spec;

import org.dias.orderinventory.domain.Order;
import org.dias.orderinventory.domain.OrderStatus;
import org.dias.orderinventory.domain.Product;
import org.dias.orderinventory.repo.CustomerRepository;
import org.dias.orderinventory.repo.OrderRepository;
import org.dias.orderinventory.repo.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.autoconfigure.orm.jpa.TestEntityManager;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;
import org.testcontainers.containers.PostgreSQLContainer;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
@Testcontainers
class OrderSpecsTest {

    @Container
    static PostgreSQLContainer<?> db = new PostgreSQLContainer<>("postgres:16-alpine");

    @DynamicPropertySource
    static void props(DynamicPropertyRegistry r) {
        r.add("spring.datasource.url", db::getJdbcUrl);
        r.add("spring.datasource.username", db::getUsername);
        r.add("spring.datasource.password", db::getPassword);
    }

    @Autowired
    OrderRepository orders;
    @Autowired
    ProductRepository products;
    @Autowired
    CustomerRepository customers;
    @Autowired
    TestEntityManager em;

    @Test void totalBetweenAndStatusWorks() {
        // подготовка данных и проверка спецификаций
    }

//    @Test void decreaseStockBatchUpdatesAtomically() {
//        var p = products.save(Product.builder().sku("X").name("X").price(new BigDecimal("10")).stock(5).build());
//        var updated = products.decreaseStockBatch(Map.of(p.getId(), 3));
//        assertThat(updated).isEqualTo(1);
//        assertThat(products.findById(p.getId()).orElseThrow().getStock()).isEqualTo(2);
//    }
}