package com.aline.tcc.infrastructure.mesa;

import static com.aline.tcc.config.constants.PathConstants.MESA;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.aline.tcc.application.dto.internal.MesaPatchRequest;
import com.aline.tcc.application.dto.internal.MesaRegistrationRequest;
import com.aline.tcc.application.service.mesa.MesaService;
import com.aline.tcc.config.exception.exeptions.ResourceNotFoundException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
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
public class MesaControllerImplTest {

    @Autowired
    private WebApplicationContext context;

    @Autowired
    private ObjectMapper objectMapper;

    private MockMvc mockMvc;

    @MockitoBean
    private MesaService mesaService;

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

        mockMvc.perform(delete(MESA + "/{mesaId}", id).contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isNoContent());
    }

    @Test
    @WithMockUser
    void testDeletarMesa_whenDeleteRequestIsInvalid_thenReturns404() throws Exception {
        Long id = 1L;

        Mockito.doThrow(new ResourceNotFoundException("Prato não encontrado título", "Prato não encontrado detalhe"))
                .when(mesaService)
                .apagarMesa(id);

        try {
            mockMvc.perform(delete(MESA + "/{mesaId}", id).contentType(MediaType.APPLICATION_JSON))
                    .andExpect(status().isNotFound());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Test
    void testDeletarMesa_whenUnauthorized_thenReturns403() throws Exception {
        Long id = 1L;

        mockMvc.perform(delete(MESA + "/{mesaId}", id).contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isForbidden());
    }
}
