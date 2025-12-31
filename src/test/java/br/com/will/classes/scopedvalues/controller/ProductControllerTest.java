package br.com.will.classes.scopedvalues.controller;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.web.servlet.MockMvc;

import static br.com.will.classes.scopedvalues.context.CorrelationContext.CORRELATION_ID_HEADER;
import static org.hamcrest.Matchers.notNullValue;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(ProductController.class)
class ProductControllerTest {

    private final String uriTemplate = "/api/products";

    @Autowired
    private MockMvc mockMvc;

    @Test
    void shouldReturnProductsAndCorrelationIdHeader() throws Exception {
        var correlationId = "test-correlation-123";
        mockMvc.perform(
                        get(uriTemplate)
                                .header(CORRELATION_ID_HEADER, correlationId)
                )
                .andExpect(status().isOk())
                .andExpect(header().string(CORRELATION_ID_HEADER, correlationId))
                .andExpect(jsonPath("$[0].name").value("Laptop"));
    }

    @Test
    void shouldGenerateCorrelationIdWhenMissing() throws Exception {
        mockMvc.perform(get(uriTemplate))
                .andExpect(status().isOk())
                .andExpect(header().string(CORRELATION_ID_HEADER, notNullValue()));
    }

}
