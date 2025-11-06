package org.dias.orderinventory.repo.custom;

import java.util.Map;

public interface StockOpsRepository {
    int decreaseStockBatch(Map<Long,Integer> productIdToQty);
}