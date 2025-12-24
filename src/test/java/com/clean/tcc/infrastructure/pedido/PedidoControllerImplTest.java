package com.clean.tcc.infrastructure.pedido;

import static com.clean.tcc.config.constants.PathConstants.PEDIDO;
import static org.hamcrest.Matchers.hasKey;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.clean.tcc.application.dto.internal.CriarPedidoRequest;
import com.clean.tcc.application.service.pedido.PedidoServiceImpl;
import com.clean.tcc.domain.enums.Status;
import com.clean.tcc.presentation.controller.pedido.PedidoControllerImpl;
import com.clean.tcc.presentation.controller.prato.PratoControllerImpl;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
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
@WebMvcTest(PedidoControllerImpl.class)
@AutoConfigureMockMvc
public class PedidoControllerImplTest {

    @Autowired
    private WebApplicationContext context;

    @Autowired
    private ObjectMapper objectMapper;

    private MockMvc mockMvc;

    @MockitoBean
    private PedidoServiceImpl pedidoServiceImpl;

    @MockitoBean
    private MessageSourceAccessor sourceAccessor;

    @BeforeEach
    public void setup() {
        mockMvc = MockMvcBuilders.webAppContextSetup(context)
                .apply(SecurityMockMvcConfigurers.springSecurity())
                .build();
    }

    @Test
    @WithMockUser
    void testCriarPedido_whenInvalidRequest_thenReturnBadRequestStatus() throws Exception {

        CriarPedidoRequest request = CriarPedidoRequest.builder().build();
        var requestJson = objectMapper.writeValueAsString(request);

        String[] invalidFields = {"mesaId", "status", "itens"};

        var resultActions = mockMvc.perform(post(PEDIDO).content(requestJson)
                        .contentType(MediaType.APPLICATION_JSON)
                        .with(csrf()))
                .andExpect(status().isBadRequest());

        for (String invalidParam : invalidFields) {
            resultActions.andExpect(jsonPath("$.errors", hasKey(invalidParam)));
        }
    }

    @Test
    @WithMockUser(username = "1", roles = "USER")
    void testCriarPedido_whenValidRequest_thenReturnCreatedStatus() throws Exception {
        CriarPedidoRequest request = CriarPedidoRequest.builder()
                .mesaId(1L)
                .status(Status.EM_PREPARO)
                .itens(List.of(1L, 2L, 3L))
                .build();

        pedidoServiceImpl.criarPedido(request);
        var requestJson = objectMapper.writeValueAsString(request);
        mockMvc.perform(post(PEDIDO).content(requestJson)
                        .contentType(MediaType.APPLICATION_JSON)
                        .with(csrf()))
                .andExpect(status().isCreated());
    }

    @Test
    @WithMockUser(roles = "ADMIN")
    void testGerarResumoPedidos_whenValidRequest_thenReturnOkStatus() throws Exception {
        mockMvc.perform(post(PEDIDO + "/resumo")
                        .contentType(MediaType.APPLICATION_JSON)
                        .with(csrf()))
                .andExpect(status().isOk());
    }

    //@Test
    //@WithMockUser(username = "1", roles = "USER")
    //void testGerarResumoPedidos_whenValidRequest_thenReturnForbiddenStatus() throws Exception {
    //    mockMvc.perform(post(PEDIDO + "/resumo")
    //                    .contentType(MediaType.APPLICATION_JSON)
    //                    .with(csrf()))
    //            .andExpect(status().isForbidden());
    // }
}
