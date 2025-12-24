package com.clean.tcc.infrastructure.mesa;

import static com.clean.tcc.config.constants.PathConstants.MESA;
import static org.mockito.Mockito.when;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.clean.tcc.application.dto.internal.*;
import com.clean.tcc.application.service.mesa.MesaService;
import com.clean.tcc.config.exception.exeptions.ResourceNotFoundException;
import com.clean.tcc.domain.enums.Categoria;
import com.clean.tcc.domain.enums.Status;
import com.clean.tcc.presentation.controller.mesa.MesaControllerImpl;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.context.support.MessageSourceAccessor;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.security.test.web.servlet.setup.SecurityMockMvcConfigurers;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.context.WebApplicationContext;

import java.util.List;

//@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@WebMvcTest(MesaControllerImpl.class)
@AutoConfigureMockMvc
public class MesaControllerImplTest {

    @Autowired
    private WebApplicationContext context;

    @Autowired
    private ObjectMapper objectMapper;

    private MockMvc mockMvc;

    @MockitoBean
    private MesaService mesaService;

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
    void testRegisterMesa_whenValidData_thenReturns201() throws Exception {
        MesaRegistrationRequest mesaRequest =
                MesaRegistrationRequest.builder().identificador("MESA001").build();

        mockMvc.perform(post(MESA)
                        .contentType(MediaType.APPLICATION_JSON)
                        .with(csrf())
                        .content(objectMapper.writeValueAsString(mesaRequest)))
                .andExpect(status().isCreated());
    }

    @Test
    @WithMockUser
    void testRegisterMesa_whenInvalidData_thenReturns400() throws Exception {
        MesaRegistrationRequest mesaRequest =
                MesaRegistrationRequest.builder().identificador("").build();

        mockMvc.perform(post(MESA)
                        .contentType(MediaType.APPLICATION_JSON)
                        .with(csrf())
                        .content(objectMapper.writeValueAsString(mesaRequest)))
                .andExpect(status().isBadRequest());
    }

    @Test
    void testRegisterMesa_whenUnauthorized_thenReturns403() throws Exception {
        MesaPatchRequest mesaRequest =
                MesaPatchRequest.builder().identificador("MESA001").build();

        mockMvc.perform(post(MESA)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(mesaRequest)))
                .andExpect(status().isForbidden());
    }

    @Test
    @WithMockUser
    void testEditarMesa_whenMesaEditRequestIsInvalid_thenReturns400() throws Exception {
        Long mesaId = 1L;

        MesaPatchRequest mesaRequest =
                MesaPatchRequest.builder().identificador("").build();

        mockMvc.perform(patch(MESA + "/{mesaId}", mesaId)
                        .contentType(MediaType.APPLICATION_JSON)
                        .with(csrf())
                        .content(objectMapper.writeValueAsString(mesaRequest)))
                .andExpect(status().isBadRequest());
    }

    @Test
    @WithMockUser
    void testEditarMesa_whenMesaEditRequestIsValid_thenReturns201() throws Exception {
        Long mesaId = 1L;

        MesaPatchRequest mesaRequest =
                MesaPatchRequest.builder().identificador("MESA001").build();

        mockMvc.perform(patch(MESA + "/{mesaId}", mesaId)
                        .contentType(MediaType.APPLICATION_JSON)
                        .with(csrf())
                        .content(objectMapper.writeValueAsString(mesaRequest)))
                .andExpect(status().isNoContent());
    }

    @Test
    void testEditarMesa_whenUnauthorized_thenReturns403() throws Exception {

        MesaPatchRequest mesaRequest =
                MesaPatchRequest.builder().identificador("MESA001").build();

        mockMvc.perform(patch(MESA)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(mesaRequest)))
                .andExpect(status().isForbidden());
    }

    @Test
    @WithMockUser
    void testDeletarMesa_WhenDeleteRequestIsValid_thenReturns201() throws Exception {
        Long id = 1L;

        mockMvc.perform(delete(MESA + "/{mesaId}", id)
                        .contentType(MediaType.APPLICATION_JSON)
                        .with(csrf()))
                .andExpect(status().isNoContent());
    }

    @Test
    @WithMockUser
    void testDeletarMesa_whenDeleteRequestIsInvalid_thenReturns404() throws Exception {
        Long id = 1L;

        Mockito.doThrow(new ResourceNotFoundException("Mesa não encontrada", "Detalhe"))
                .when(mesaService)
                .apagarMesa(id);

        mockMvc.perform(delete(MESA + "/{mesaId}", id)
                        .contentType(MediaType.APPLICATION_JSON)
                        .with(csrf()))
                .andExpect(status().isNotFound());
    }

    @Test
    void testDeletarMesa_whenUnauthorized_thenReturns403() throws Exception {
        Long id = 1L;

        mockMvc.perform(delete(MESA + "/{mesaId}", id).contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isForbidden());
    }

    @Test
    @WithMockUser
    void testObterTodosPedidosPorMesa_whenMesaNotFound_thenReturns404() throws Exception {
        Long id = 1L;

        when(mesaService.obterTodosPedidosPorMesa(id))
                .thenThrow(new ResourceNotFoundException("Mesa não encontrada", "Detalhe"));

        mockMvc.perform(get(MESA + "/{mesaId}", id)
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isNotFound());
    }

    @Test
    @WithMockUser
    void testObterTodosPedidosPorMesa_whenThereIsValues_thenReturnTodosPedidosPorMesa() throws Exception {

        Long id = 1L;

        PratoPedidoGetResponse pratoPedidoGetResponse = PratoPedidoGetResponse.builder()
                .name("Prato1")
                .description("Descriçaõ Prato1")
                .price(2D)
                .disponivel(true)
                .categoria(Categoria.PRINCIPAL)
                .build();

        PedidoRegistrationResponse pedidoRegistrationResponse = PedidoRegistrationResponse.builder()
                .status(Status.CONCLUIDO)
                .observacoes("observação")
                .atendenteId(1L)
                .pratos(List.of(pratoPedidoGetResponse))
                .build();

        MesaPedidoGetResponse mesaPedidoGetResponse = MesaPedidoGetResponse.builder()
                .identificador("Mesa Identificador")
                .pedidos(List.of(pedidoRegistrationResponse))
                .build();

        when(mesaService.obterTodosPedidosPorMesa(1L)).thenReturn(mesaPedidoGetResponse);

        mockMvc.perform(MockMvcRequestBuilders.get(MESA + "/{mesaId}", id)
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(content().json(objectMapper.writeValueAsString(mesaPedidoGetResponse)));


    }
}
