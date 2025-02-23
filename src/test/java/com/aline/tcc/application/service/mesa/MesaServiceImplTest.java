package com.aline.tcc.application.service.mesa;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

import com.aline.tcc.application.dto.internal.MesaPedidoGetResponse;
import com.aline.tcc.application.dto.internal.MesaPedidoRegistrationRequest;
import com.aline.tcc.application.dto.internal.MesaRegistrationRequest;
import com.aline.tcc.application.service.atendente.AtendenteService;
import com.aline.tcc.config.exception.exeptions.EntityAlreadyExistsException;
import com.aline.tcc.config.exception.exeptions.ResourceNotFoundException;
import com.aline.tcc.domain.entity.*;
import com.aline.tcc.domain.enums.Categoria;
import com.aline.tcc.domain.enums.Status;
import com.aline.tcc.domain.repository.MesaRepository;
import com.aline.tcc.domain.repository.PedidoRepository;
import com.aline.tcc.utils.MesaBuilder;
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

    /*
        @Test
        void testCadastrarPedido_whenNotExists_thenSaveMesa() {
            Atendente atendente = new Atendente();

            List<Status> statusExcluidos = List.of(Status.CANCELADO, Status.CONCLUIDO);

            when(atendenteService.encontraUsuarioPelaAutenticacao()).thenReturn(atendente);
            when(pedidoRepository.encontraPorIdentificadorMesaEStatusNotIn(anyString(), eq(statusExcluidos)))
                    .thenReturn(Collections.emptyList());

            mesaService.cadastrar(mesa);

            verify(mesaRepository).salvar(any(Mesa.class));
        }
    */

    /*    @Test
    void testCadastrarPedido_whenExists_thenThrowEntityAlreadyExistsException() {
        Atendente atendente = new Atendente();

        List<Status> statusExcluidos = List.of(Status.CANCELADO, Status.CONCLUIDO);

        Pedido pedidoExistente = new Pedido();
        pedidoExistente.setStatus(Status.PENDENTE);

        when(atendenteService.encontraUsuarioPelaAutenticacao()).thenReturn(atendente);
        when(pedidoRepository.encontraPorIdentificadorMesaEStatusNotIn(anyString(), eq(statusExcluidos)))
                .thenReturn(List.of(pedidoExistente));

        assertThrows(EntityAlreadyExistsException.class, () -> mesaService.cadastrar(mesa));
    }*/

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
    void testEditarMesa_whenMesaNotExistsByIdentificador_thenThrowResourceNotFoundException() {
        Long id = 1L;

        var mesaRequest = MesaRegistrationRequest.builder().identificador("123").build();

        when(mesaRepository.encontrarPorIdentificador("123")).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> mesaService.atualizarMesa(id, mesaRequest));
    }

    @Test
    void testEditarMesa_whenMesaExistsByIdentificador_thenSaveMesa() {

        Long id = 1L;

        var mesaRequest = MesaRegistrationRequest.builder().identificador("123").build();

        when(mesaRepository.encontrarPorIdentificador("123")).thenReturn(Optional.of(new Mesa()));

        mesaService.atualizarMesa(id, mesaRequest);

        verify(mesaRepository).salvar(any(Mesa.class));
    }

    /*    @Override
    public MesaPedidoGetResponse obterTodosPedidosPorMesa(Long mesaId) {

        Mesa mesa = mesaRepository.encontrarMesaPorId(mesaId).orElseThrow(ExceptionFactory::resourceNotFoundException);

        return toMesaGet(mesa);
    }*/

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
                .categoria(Categoria.SALGADO)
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
