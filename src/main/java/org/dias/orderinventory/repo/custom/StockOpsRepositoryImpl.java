package org.dias.orderinventory.repo.custom;

import java.util.Map;
import jakarta.persistence.EntityManager;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

@Repository
@RequiredArgsConstructor
class StockOpsRepositoryImpl implements StockOpsRepository {
    private final EntityManager em;
    @Transactional
    public int decreaseStockBatch(Map<Long,Integer> m) {
        int updated = 0;
        for (var e : m.entrySet()) {
            updated += em.createQuery("""
          update Product p set p.stock = p.stock - :q
          where p.id = :id and p.stock >= :q
          """).setParameter("q", e.getValue()).setParameter("id", e.getKey()).executeUpdate();
        }
        return updated;
    }
}