package org.dias.orderinventory.web;

import org.dias.orderinventory.repo.CustomerRepository;
import org.dias.orderinventory.repo.OrderRepository;
import org.dias.orderinventory.repo.ProductRepository;
import org.dias.orderinventory.web.controller.OrderController;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(OrderController.class)
class OrderControllerValidationTest {

    @Autowired
    MockMvc mvc;

    @MockBean
    OrderRepository orderRepo;
    @MockBean
    ProductRepository productRepo;
    @MockBean
    CustomerRepository customerRepo;

    @Test
    void rejectsWrongTotal() throws Exception {
        var body = """
      {"items":[{"productId":1,"qty":2,"price":5.00}],"total":9.99}
    """;
        mvc.perform(post("/api/orders?customerId=1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(body))
                .andExpect(status().isBadRequest());
    }
}