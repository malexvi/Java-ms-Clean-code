package com.aline.tcc.infrastructure.pedido;

import static com.aline.tcc.config.constants.PathConstants.PEDIDO;
import static org.hamcrest.Matchers.hasKey;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.aline.tcc.application.dto.internal.CriarPedidoRequest;
import com.aline.tcc.application.service.pedido.PedidoServiceImpl;
import com.aline.tcc.domain.enums.Status;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.security.test.web.servlet.setup.SecurityMockMvcConfigurers;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.context.WebApplicationContext;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@AutoConfigureMockMvc
public class PedidoControllerImplTest {

    @Autowired
    private WebApplicationContext context;

    @Autowired
    private ObjectMapper objectMapper;

    private MockMvc mockMvc;

    @MockitoBean
    private PedidoServiceImpl pedidoServiceImpl;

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

        var resultActions = mockMvc.perform(post(PEDIDO).content(requestJson).contentType(MediaType.APPLICATION_JSON))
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
        mockMvc.perform(post(PEDIDO).content(requestJson).contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isCreated());
    }

    @Test
    @WithMockUser(roles = "ADMIN")
    void testGerarResumoPedidos_whenValidRequest_thenReturnOkStatus() throws Exception {
        mockMvc.perform(post(PEDIDO + "/resumo").contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk());
    }

    @Test
    @WithMockUser(username = "1", roles = "USER")
    void testGerarResumoPedidos_whenValidRequest_thenReturnForbiddenStatus() throws Exception {
        mockMvc.perform(post(PEDIDO + "/resumo").contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isForbidden());
    }
}
