package org.dias.orderinventory.web;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.dias.orderinventory.domain.OrderStatus;
import org.dias.orderinventory.repo.ProductRepository;
import org.dias.orderinventory.service.OrderService;
import org.dias.orderinventory.web.controller.OrderController;
import org.dias.orderinventory.web.dto.OrderDto;
import org.dias.orderinventory.web.dto.OrderItemDto;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.HttpStatus;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.web.server.ResponseStatusException;

import java.math.BigDecimal;
import java.util.List;

import static org.hamcrest.Matchers.startsWith;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.Mockito.when;
import static org.springframework.http.MediaType.APPLICATION_JSON;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(OrderController.class)
class OrderControllerWebTest {

    @Autowired MockMvc mvc;
    @Autowired ObjectMapper om;

    @MockBean OrderService orderService;          // контроллер зависит от сервиса
    @MockBean ProductRepository productRepository; // валидатор @StockAvailable

    @Test
    void create_badTotal_returnsProblem400() throws Exception {
        var bad = new OrderDto(
                List.of(new OrderItemDto(1L, 2, new BigDecimal("100.00"))),
                new BigDecimal("50.00") // сумма не сходится
        );

        mvc.perform(post("/api/orders?customerId=1")
                        .contentType(APPLICATION_JSON)
                        .content(om.writeValueAsString(bad)))
                .andExpect(status().isBadRequest())
                .andExpect(header().string("Content-Type", startsWith("application/problem+json")))
                .andExpect(jsonPath("$.title").value("Validation failed"));
    }

    @Test
    void create_ok_returns201() throws Exception {
        when(productRepository.existsByIdAndStockGreaterThanEqual(1L, 2)).thenReturn(true);
        when(orderService.create(any(), anyLong())).thenAnswer(inv ->
                // вернём что-то мапперед в OrderView внутри сервиса; здесь нам хватает 201
                new org.dias.orderinventory.domain.Order()
        );

        var dto = new OrderDto(
                List.of(new OrderItemDto(1L, 2, new BigDecimal("100.00"))),
                new BigDecimal("200.00")
        );

        mvc.perform(post("/api/orders?customerId=1")
                        .contentType(APPLICATION_JSON)
                        .content(om.writeValueAsString(dto)))
                .andExpect(status().isCreated());
    }

    @Test
    void create_conflict_returns409Problem() throws Exception {
        when(productRepository.existsByIdAndStockGreaterThanEqual(1L, 5)).thenReturn(true);
        when(orderService.create(any(), anyLong()))
                .thenThrow(new ResponseStatusException(HttpStatus.CONFLICT, "Stock changed, retry"));

        var dto = new OrderDto(
                List.of(new OrderItemDto(1L, 5, new BigDecimal("10.00"))),
                new BigDecimal("50.00")
        );

        mvc.perform(post("/api/orders?customerId=1")
                        .contentType(APPLICATION_JSON)
                        .content(om.writeValueAsString(dto)))
                .andExpect(status().isConflict())
                .andExpect(header().string("Content-Type", startsWith("application/problem+json")));
    }

    @Test
    void search_filters_work() throws Exception {
        mvc.perform(get("/api/orders")
                        .param("status", OrderStatus.PAID.name())
                        .param("minTotal", "100")
                        .param("maxTotal", "500")
                        .param("phone", "900-111"))
                .andExpect(status().isOk());
        // Тело можно детализировать под твой OrderView (content[], paging и т. п.)
    }
}