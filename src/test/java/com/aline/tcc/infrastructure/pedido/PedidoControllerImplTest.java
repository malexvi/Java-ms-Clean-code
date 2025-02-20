package com.aline.tcc.infrastructure.pedido;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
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

    /*@WithMockUser
    @Transactional
    @Test
    void testRegisterPedido_whenValidRequest_thenReturnCreated() throws Exception {

        List<CriarPratoRequest> pratos = new ArrayList<>();

        PedidoRegistrationRequest request = PedidoRegistrationRequest.builder()
                .status(Status.EM_PREPARO)
                .observacoes("Sem cebola, por favor.")
                .pratos(pratos)
                .build();

        String requestJson = objectMapper.writeValueAsString(request);

        mockMvc.perform(post(MESA).contentType(MediaType.APPLICATION_JSON).content(requestJson))
                .andExpect(status().isCreated());
    }

    @WithMockUser
    @Transactional
    @Test
    void testRegisterPedido_whenInvalidRequest_thenReturnBadRequest() throws Exception {

        PedidoRegistrationRequest request = PedidoRegistrationRequest.builder()
                .status(Status.EM_PREPARO)
                .observacoes("")
                .pratos(null)
                .build();

        String requestJson = objectMapper.writeValueAsString(request);

        mockMvc.perform(post(MESA).contentType(MediaType.APPLICATION_JSON).content(requestJson))
                .andExpect(status().isBadRequest());
    }

    @Test
    @Transactional
    void testRegisterPedido_whenNonAuthenticated_thenReturnUnauthorized() throws Exception {

        List<CriarPratoRequest> pratos = new ArrayList<>();

        PedidoRegistrationRequest request = PedidoRegistrationRequest.builder()
                .status(Status.EM_PREPARO)
                .observacoes("Sem cebola, por favor.")
                .pratos(pratos)
                .build();

        String requestJson = objectMapper.writeValueAsString(request);

        mockMvc.perform(post(MESA).contentType(MediaType.APPLICATION_JSON).content(requestJson))
                .andExpect(status().isForbidden());
    }*/
}
