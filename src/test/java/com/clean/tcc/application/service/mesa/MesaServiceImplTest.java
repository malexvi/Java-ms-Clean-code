package com.clean.tcc.application.service.mesa;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

import com.clean.tcc.application.dto.internal.MesaPedidoGetResponse;
import com.clean.tcc.application.dto.internal.MesaPedidoRegistrationRequest;
import com.clean.tcc.application.dto.internal.MesaRegistrationRequest;
import com.clean.tcc.application.service.atendente.AtendenteService;
import com.clean.tcc.config.exception.exeptions.EntityAlreadyExistsException;
import com.clean.tcc.config.exception.exeptions.ResourceNotFoundException;
import com.aline.tcc.domain.entity.*;
import com.clean.tcc.domain.entity.*;
import com.clean.tcc.domain.enums.Categoria;
import com.clean.tcc.domain.enums.Status;
import com.clean.tcc.domain.repository.MesaRepository;
import com.clean.tcc.domain.repository.PedidoRepository;
import com.clean.tcc.utils.MesaBuilder;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
public class MesaServiceImplTest {

    @Mock
    private MesaRepository mesaRepository;

    @Mock
    private PedidoRepository pedidoRepository;

    @Mock
    private AtendenteService atendenteService;

    @InjectMocks
    private MesaServiceImpl mesaService;

    MesaPedidoRegistrationRequest mesa;

    @BeforeEach
    void setup() {
        mesa = MesaBuilder.mesaRegistrationRequest();
    }

    @Test
    void testCriarMesa_whenMesaExistsByIdentificador_thenThrowEntityAlreadyExistsException() {
        var mesaRequest = MesaRegistrationRequest.builder().identificador("123").build();

        when(mesaRepository.encontrarPorIdentificador("123")).thenReturn(Optional.of(new Mesa()));

        assertThrows(EntityAlreadyExistsException.class, () -> mesaService.criarNovaMesa(mesaRequest));
    }

    @Test
    void testCriarMesa_whenMesaNotExistsByIdentificador_thenSaveMesa() {
        var mesaRequest = MesaRegistrationRequest.builder().identificador("123").build();

        when(mesaRepository.encontrarPorIdentificador("123")).thenReturn(Optional.empty());

        mesaService.criarNovaMesa(mesaRequest);

        verify(mesaRepository).salvar(any(Mesa.class));
    }

    @Test
    void testEditarMesa_whenMesaNotExists_thenThrowResourceNotFoundException() {
        MesaRegistrationRequest request = MesaRegistrationRequest.builder().build();

        when(mesaRepository.encontrarMesaPorId(1L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> mesaService.atualizarMesa(1L, request));
        verify(mesaRepository, never()).salvar(any(Mesa.class));
    }

    @Test
    void testEditarMesa_wheMesaExists_thenEditMesa() {
        Mesa mesa = Mesa.builder().id(1L).identificador("MESA001").build();
        MesaRegistrationRequest request =
                MesaRegistrationRequest.builder().identificador("MESA002").build();

        when(mesaRepository.encontrarMesaPorId(mesa.getId())).thenReturn(Optional.of(mesa));

        mesaService.atualizarMesa(1L, request);

        verify(mesaRepository)
                .salvar(argThat(mesaSalva -> mesaSalva.getIdentificador().equals(request.getIdentificador())));
    }

    @Test
    void testObterTodosPedidosPorMesa_whenMesaNotExists_thenThrowResourceNotFoundException() {
        when(mesaRepository.encontrarMesaPorId(anyLong())).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> mesaService.obterTodosPedidosPorMesa(1L));
    }

    @Test
    void testObterTodosPedidosPorMesa_whenMesaExists_thenObterTodosPedidosPorMesa() {
        Prato prato = Prato.builder()
                .id(1L)
                .name("Pizza")
                .preco(25.0)
                .description("Descrição do Prato Teste")
                .categoria(Categoria.BEBIDA)
                .build();

        Pedido pedido = Pedido.builder()
                .status(Status.PENDENTE)
                .observacoes("Sem cebola")
                .atendente(Atendente.builder().id(1L).build())
                .itens(List.of(new ItemPedido(prato, 2, null)))
                .build();

        Mesa mesa = Mesa.builder().identificador("123").pedidos(List.of(pedido)).build();

        when(mesaRepository.encontrarMesaPorId(1L)).thenReturn(Optional.of(mesa));

        MesaPedidoGetResponse response = mesaService.obterTodosPedidosPorMesa(1L);

        assertNotNull(response);
        assertEquals("123", response.getIdentificador());
        assertEquals(1, response.getPedidos().size());
        assertEquals(Status.PENDENTE, response.getPedidos().get(0).getStatus());
        assertEquals("Sem cebola", response.getPedidos().get(0).getObservacoes());
        assertEquals(1L, response.getPedidos().get(0).getAtendenteId());
        assertEquals(1, response.getPedidos().get(0).getPratos().size());
        assertEquals("Pizza", response.getPedidos().get(0).getPratos().get(0).getName());
        assertEquals(25.0, response.getPedidos().get(0).getPratos().get(0).getPrice());

        // Verifica se o repositório foi chamado corretamente
        verify(mesaRepository).encontrarMesaPorId(1L);
    }
}
