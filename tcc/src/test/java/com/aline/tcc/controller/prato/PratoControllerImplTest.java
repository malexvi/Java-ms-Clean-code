package com.aline.tcc.controller.prato;

import com.aline.tcc.domain.dto.internal.CriarPratoRequest;
import com.aline.tcc.domain.enums.Categoria;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.security.test.web.servlet.setup.SecurityMockMvcConfigurers;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.context.WebApplicationContext;

import static com.aline.tcc.constants.PathConstants.PRATO;
import static org.hamcrest.Matchers.hasKey;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@AutoConfigureMockMvc
public class PratoControllerImplTest {

    @Autowired
    private WebApplicationContext context;

    @Autowired
    private ObjectMapper objectMapper;

    private MockMvc mockMvc;


    @BeforeEach
    public void setup() {
        mockMvc = MockMvcBuilders.webAppContextSetup(context)
                .apply(SecurityMockMvcConfigurers.springSecurity())
                .build();
    }


    @Test
    @WithMockUser
    void testRegisterPrato_whenValidRequest_thenReturnCreatedStatus() throws Exception {

        CriarPratoRequest request = CriarPratoRequest.builder()
                .name("Prato Teste")
                .description("Descrição do Prato Teste")
                .price(10.0)
                .categoria(Categoria.SALGADO)
                .build();
        String requestBody = objectMapper.writeValueAsString(request);

        mockMvc.perform(post("/prato")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(requestBody))
                .andExpect(status().isCreated());
    }

    @Test
    @WithMockUser
    void testRegisterPrato_whenInvalidRequest_thenReturnBadRequestStatus() throws Exception {

        CriarPratoRequest request = CriarPratoRequest.builder().build();
        var requestJson = objectMapper.writeValueAsString(request);

        String[] invalidFields = {"name", "description", "price", "categoria"};

        var resultActions = mockMvc.perform(post(PRATO)
                        .content(requestJson)
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isBadRequest());

        for (String invalidParam : invalidFields) {
            resultActions.andExpect(jsonPath("$.errors", hasKey(invalidParam)));
        }
    }

    @Test
    void testRegisterPrato_whenNoAuthentication_thenReturnUnauthorizedStatus() throws Exception {

        CriarPratoRequest request = CriarPratoRequest.builder()
                .name("Prato Teste")
                .description("Descrição do Prato Teste")
                .price(10.0)
                .categoria(Categoria.SALGADO)
                .build();
        String requestBody = objectMapper.writeValueAsString(request);

        mockMvc.perform(post(PRATO)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(requestBody))
                .andExpect(status().isForbidden());
    }
}
