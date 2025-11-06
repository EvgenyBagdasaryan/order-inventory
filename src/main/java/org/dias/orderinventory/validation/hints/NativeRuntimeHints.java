package org.dias.orderinventory.validation.hints;

import org.springframework.aot.hint.MemberCategory;
import org.springframework.aot.hint.RuntimeHints;
import org.springframework.aot.hint.RuntimeHintsRegistrar;
import org.springframework.context.annotation.Configuration;
import org.dias.orderinventory.web.dto.OrderDto;

@Configuration
public class NativeRuntimeHints implements RuntimeHintsRegistrar {
    @Override public void registerHints(RuntimeHints hints, ClassLoader cl) {
        hints.reflection().registerType(OrderDto.class, MemberCategory.values());
    }
}