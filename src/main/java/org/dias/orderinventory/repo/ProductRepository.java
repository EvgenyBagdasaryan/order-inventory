package org.dias.orderinventory.repo;

import org.dias.orderinventory.domain.Product;
import org.dias.orderinventory.repo.custom.StockOpsRepository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductRepository
        extends JpaRepository<Product, Long>, StockOpsRepository {

    // Ускоренная проверка наличия нужного остатка
    boolean existsByIdAndStockGreaterThanEqual(Long id, int stock);
}