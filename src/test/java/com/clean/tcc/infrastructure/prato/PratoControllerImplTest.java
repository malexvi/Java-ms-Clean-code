package com.clean.tcc.infrastructure.prato;

import static com.clean.tcc.config.constants.PathConstants.PRATO;
import static org.hamcrest.Matchers.hasKey;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.clean.tcc.application.dto.internal.CriarPratoRequest;
import com.clean.tcc.application.service.prato.PratoService;
import com.clean.tcc.config.exception.exeptions.ResourceNotFoundException;
import com.clean.tcc.domain.enums.Categoria;
import com.clean.tcc.presentation.controller.prato.PratoControllerImpl;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.transaction.Transactional;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.support.MessageSourceAccessor;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.security.test.web.servlet.setup.SecurityMockMvcConfigurers;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.context.WebApplicationContext;

//@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@WebMvcTest(PratoControllerImpl.class)
@AutoConfigureMockMvc
public class PratoControllerImplTest {

    @Autowired
    private WebApplicationContext context;

    @Autowired
    private ObjectMapper objectMapper;

    private MockMvc mockMvc;

    @MockitoBean
    private PratoService pratoService;

    @MockitoBean
    private MessageSourceAccessor messageSourceAccessor;

    @BeforeEach
    public void setup() {
        mockMvc = MockMvcBuilders.webAppContextSetup(context)
                .apply(SecurityMockMvcConfigurers.springSecurity())
                .build();
    }

    @Test
    @WithMockUser
    //@Transactional
    void testRegisterPrato_whenValidRequest_thenReturnCreatedStatus() throws Exception {

        CriarPratoRequest request = CriarPratoRequest.builder()
                .name("Prato Teste")
                .description("Descrição do Prato Teste")
                .price(10.0)
                .categoria(Categoria.BEBIDA)
                .build();
        String requestBody = objectMapper.writeValueAsString(request);

        mockMvc.perform(post("/prato").contentType(MediaType.APPLICATION_JSON)
                        .content(requestBody)
                        .with(csrf()))
                .andExpect(status().isCreated());
    }

    @Test
    @WithMockUser
    void testRegisterPrato_whenInvalidRequest_thenReturnBadRequestStatus() throws Exception {

        CriarPratoRequest request = CriarPratoRequest.builder().build();
        var requestJson = objectMapper.writeValueAsString(request);

        String[] invalidFields = {"name", "description", "price", "categoria"};

        var resultActions = mockMvc.perform(post(PRATO).content(requestJson)
                        .contentType(MediaType.APPLICATION_JSON)
                        .with(csrf()))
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
                .categoria(Categoria.BEBIDA)
                .build();
        String requestBody = objectMapper.writeValueAsString(request);

        mockMvc.perform(post(PRATO).contentType(MediaType.APPLICATION_JSON).
                        content(requestBody))
                .andExpect(status().isForbidden());
    }

    @Test
    @WithMockUser
    void testEditarPrato_ValidRequest_ReturnsNoContent() throws Exception {
        Long pratoId = 1L;

        CriarPratoRequest request = CriarPratoRequest.builder()
                .name("Prato Atualizado")
                .description("Descrição atualizada do prato")
                .price(20.0)
                .disponivel(true)
                .categoria(Categoria.BEBIDA)
                .build();

        String requestBody = objectMapper.writeValueAsString(request);

        mockMvc.perform(patch(PRATO + "/{pratoId}", pratoId)
                        .contentType(MediaType.APPLICATION_JSON)
                        .with(csrf())
                        .content(requestBody))
                .andExpect(status().isNoContent());

        Mockito.verify(pratoService).editarPrato(pratoId, request);
    }

    @Test
    @WithMockUser
    void testEditarPrato_PratoNotFound_ReturnsNotFound() throws Exception {
        Long pratoId = 999L;

        CriarPratoRequest request = CriarPratoRequest.builder()
                .name("Prato Inexistente")
                .description("Descrição do prato inexistente")
                .price(15.0)
                .disponivel(true)
                .categoria(Categoria.BEBIDA)
                .build();

        String requestBody = objectMapper.writeValueAsString(request);

        Mockito.doThrow(new ResourceNotFoundException("Prato não encontrado título", "Prato não encontrado detalhe"))
                .when(pratoService)
                .editarPrato(pratoId, request);

        mockMvc.perform(patch(PRATO + "/{pratoId}", pratoId)
                        .contentType(MediaType.APPLICATION_JSON)
                        .with(csrf())
                        .content(requestBody))
                .andExpect(status().isNotFound());
    }

    @Test
    @WithMockUser(roles = "ADMIN")
    void testDeletarPrato_whenPratoNotFound_thenThrowResourceNotFoundExceptionAndNotFound() {
        Long pratoId = 1L;

        Mockito.doThrow(new ResourceNotFoundException("Prato não encontrado título", "Prato não encontrado detalhe"))
                .when(pratoService)
                .deletarPrato(pratoId);

        try {
            mockMvc.perform(delete(PRATO + "/{pratoId}", pratoId)
                            .contentType(MediaType.APPLICATION_JSON)
                            .with(csrf()))
                    .andExpect(status().isNotFound());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Test
    @WithMockUser(roles = "ADMIN")
    void testDeletarPrato_whenValidRequest_thenNoContent() throws Exception {
        Long pratoId = 1L;

        mockMvc.perform(delete(PRATO + "/{pratoId}", pratoId).
                        contentType(MediaType.APPLICATION_JSON)
                        .with(csrf()))
                .andExpect(status().isNoContent());
    }
}
