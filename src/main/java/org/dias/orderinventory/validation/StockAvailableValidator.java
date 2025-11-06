package org.dias.orderinventory.validation;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.dias.orderinventory.repo.ProductRepository;
import org.dias.orderinventory.web.dto.OrderDto;
import org.springframework.transaction.annotation.Transactional;

@Component
@Transactional(readOnly = true)
@RequiredArgsConstructor
public class StockAvailableValidator implements ConstraintValidator<StockAvailable, OrderDto> {
    private final ProductRepository productRepository;

    @Override
    public boolean isValid(OrderDto dto, ConstraintValidatorContext c) {
        if (dto == null || dto.items() == null) return true;
        return dto.items().stream().allMatch(i ->
                productRepository.existsByIdAndStockGreaterThanEqual(i.productId(), i.qty()));
    }
}