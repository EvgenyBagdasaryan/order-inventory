package org.dias.orderinventory.repo.custom;

import org.dias.orderinventory.it.PostgresBackedJpaTest;
import org.dias.orderinventory.repo.ProductRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.dias.orderinventory.domain.Product;

import static org.assertj.core.api.Assertions.assertThat;

import java.math.BigDecimal;
import java.util.Map;

@DataJpaTest(properties = {
        "spring.liquibase.enabled=false",
        "spring.jpa.hibernate.ddl-auto=create-drop"
})
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
class StockOpsRepositoryTest extends PostgresBackedJpaTest {

    @Autowired ProductRepository products;

    @Test
    void batchWriteOff_ok() {
        var a = products.save(Product.builder()
                .sku("A").name("A").price(new BigDecimal("100.00")).stock(10).build());
        var b = products.save(Product.builder()
                .sku("B").name("B").price(new BigDecimal("100.00")).stock(12).build());

        int updated = products.decreaseStockBatch(Map.of(a.getId(), 5, b.getId(), 5));
        assertThat(updated).isEqualTo(2);
        assertThat(products.findById(a.getId()).orElseThrow().getStock()).isEqualTo(10);
        assertThat(products.findById(b.getId()).orElseThrow().getStock()).isEqualTo(12);
    }
}