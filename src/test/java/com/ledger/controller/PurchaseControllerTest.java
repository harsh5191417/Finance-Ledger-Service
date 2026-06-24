package com.ledger.controller;

import com.ledger.service.PurchaseService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

/**
 * Web layer integration tests for {@link PurchaseController}.
 * Uses {@link WebMvcTest} to focus on controller logic, request mapping,
 * and security filter chain integration without loading the full application context.
 */
@WebMvcTest(PurchaseController.class)
public class PurchaseControllerTest {

    /**
     * Entry point for testing Spring MVC without starting the full HTTP server.
     */
    @Autowired
    private MockMvc mockMvc;

    /**
     * Mocked service dependency, replacing the real {@link PurchaseService}
     * during the web-layer test scope.
     */
    @MockitoBean
    private PurchaseService purchaseService;

    /**
     * Verifies that the purchase endpoint returns 200 OK when accessed
     * by an authenticated user.
     *
     * @throws Exception if the request execution fails.
     */
    @Test
    @WithMockUser
    void shouldReturnOkWhenAuthenticated() throws Exception {
        mockMvc.perform(get("/api/purchases/f78c0e5a-a210-4077-acd9-675323387e1a")
                        .param("currencyCode", "Euro Zone-Euro"))
                .andExpect(status().isOk());
    }
}