package com.aline.tcc.controller.pedido;

import static com.aline.tcc.constants.PathConstants.PEDIDO;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.aline.tcc.domain.dto.internal.PedidoRegistrationRequest;
import com.aline.tcc.domain.entity.Prato;
import com.aline.tcc.domain.enums.Status;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.transaction.Transactional;
import java.util.ArrayList;
import java.util.List;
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

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@AutoConfigureMockMvc
public class PedidoControllerImplTest {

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
    @Transactional
    void testRegisterPedido_whenValidRequest_thenReturnCreated() throws Exception {

        List<Prato> pratos = new ArrayList<>();

        PedidoRegistrationRequest request = PedidoRegistrationRequest.builder()
                .status(Status.EM_PREPARO)
                .observacoes("Sem cebola, por favor.")
                .pratos(pratos)
                .build();

        String requestJson = objectMapper.writeValueAsString(request);

        mockMvc.perform(post(PEDIDO).contentType(MediaType.APPLICATION_JSON).content(requestJson))
                .andExpect(status().isCreated());
    }

    @Test
    @WithMockUser
    @Transactional
    void testRegisterPedido_whenInvalidRequest_thenReturnBadRequest() throws Exception {

        PedidoRegistrationRequest request = PedidoRegistrationRequest.builder()
                .status(Status.EM_PREPARO)
                .observacoes("")
                .pratos(null)
                .build();

        String requestJson = objectMapper.writeValueAsString(request);

        mockMvc.perform(post(PEDIDO).contentType(MediaType.APPLICATION_JSON).content(requestJson))
                .andExpect(status().isBadRequest());
    }

    @Test
    @Transactional
    void testRegisterPedido_whenNonAuthenticated_thenReturnUnauthorized() throws Exception {

        List<Prato> pratos = new ArrayList<>();

        PedidoRegistrationRequest request = PedidoRegistrationRequest.builder()
                .status(Status.EM_PREPARO)
                .observacoes("Sem cebola, por favor.")
                .pratos(pratos)
                .build();

        String requestJson = objectMapper.writeValueAsString(request);

        mockMvc.perform(post(PEDIDO).contentType(MediaType.APPLICATION_JSON).content(requestJson))
                .andExpect(status().isForbidden());
    }
}
