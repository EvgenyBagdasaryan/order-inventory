package org.dias.orderinventory.repo.custom;

import org.dias.orderinventory.domain.Product;
import org.dias.orderinventory.repo.ProductRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;
import org.testcontainers.containers.PostgreSQLContainer;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;

import java.math.BigDecimal;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
@Testcontainers
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE) // не заменять БД
class StockOpsRepositoryImplTest {

    @Container
    static PostgreSQLContainer<?> pg = new PostgreSQLContainer<>("postgres:16-alpine");

    @DynamicPropertySource
    static void props(DynamicPropertyRegistry r) {
        r.add("spring.datasource.url", pg::getJdbcUrl);
        r.add("spring.datasource.username", pg::getUsername);
        r.add("spring.datasource.password", pg::getPassword);
    }

    @Autowired ProductRepository products;

    @Test
    void decreaseStock_allOk_updatesAll() {
        var a = products.save(Product.builder().sku("A").name("A").price(new BigDecimal("100.00")).stock(10).build());
        var b = products.save(Product.builder().sku("B").name("B").price(new BigDecimal("100.00")).stock(12).build());

        int updated = products.decreaseStockBatch(Map.of(a.getId(), 5, b.getId(), 5));
        assertThat(updated).isEqualTo(2);

        assertThat(products.findById(a.getId()).orElseThrow().getStock()).isEqualTo(10);
        assertThat(products.findById(b.getId()).orElseThrow().getStock()).isEqualTo(12);
    }

    @Test
    void decreaseStock_notEnough_updatesPartially() {
        var a = products.save(Product.builder().sku("A").name("A").price(new BigDecimal("100.00")).stock(2).build());
        var b = products.save(Product.builder().sku("B").name("B").price(new BigDecimal("50.00")).stock(12).build());

        int updated = products.decreaseStockBatch(Map.of(a.getId(), 5, b.getId(), 5));
        assertThat(updated).isEqualTo(1); // списался только B
    }
}