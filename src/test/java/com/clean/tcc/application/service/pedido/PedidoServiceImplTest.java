package com.clean.tcc.application.service.pedido;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import com.clean.tcc.application.dto.internal.CriarPedidoRequest;
import com.clean.tcc.application.service.atendente.AtendenteService;
import com.clean.tcc.config.exception.ExceptionFactory;
import com.clean.tcc.config.exception.exeptions.EntityAlreadyExistsException;
import com.clean.tcc.config.exception.exeptions.ResourceNotFoundException;
import com.clean.tcc.domain.entity.Mesa;
import com.clean.tcc.domain.enums.Status;
import com.clean.tcc.domain.repository.MesaRepository;
import com.clean.tcc.domain.repository.PedidoRepository;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class PedidoServiceImplTest {

    @Mock
    private PedidoRepository pedidoRepository;

    @Mock
    private MesaRepository mesaRepository;

    @Mock
    private AtendenteService atendenteService;

    @Mock
    private PedidoHelper pedidoHelper;

    @InjectMocks
    private PedidoServiceImpl pedidoServiceImpl;

    @Test
    void criarPedido_whenMesaNotFound_thenThrowResourceNotFoundException() {
        // Preparação
        CriarPedidoRequest request = CriarPedidoRequest.builder()
                .mesaId(1L)
                .status(Status.PENDENTE)
                .observacoes("Sem cebola")
                .itens(List.of(1L, 2L))
                .build();
        // Simula que a mesa não foi encontrada
        when(mesaRepository.encontrarMesaPorId(1L)).thenReturn(Optional.empty());

        // Execução e verificação
        assertThrows(ResourceNotFoundException.class, () -> pedidoServiceImpl.criarPedido(request));
        verify(pedidoHelper, never()).verificarPedidoAtivoNaMesa(any());
        verify(pedidoRepository, never()).salvarPedido(any());
    }

    @Test
    void criarPedido_whenPedidoActiveAlreadyExists_thenThrowEntityAlreadyExistsException() {
        CriarPedidoRequest request = CriarPedidoRequest.builder()
                .mesaId(1L)
                .status(Status.PENDENTE)
                .observacoes("Sem cebola")
                .itens(List.of(1L, 2L))
                .build();

        Mesa mesa = new Mesa();
        mesa.setIdentificador("Mesa1");
        when(mesaRepository.encontrarMesaPorId(1L)).thenReturn(Optional.of(mesa));

        // Simula que o helper lança exceção ao encontrar um pedido ativo para a mesa
        doThrow(ExceptionFactory.entityAlreadyExistsException("Pedido já existe"))
                .when(pedidoHelper)
                .verificarPedidoAtivoNaMesa("Mesa1");

        // Execução e verificação
        assertThrows(EntityAlreadyExistsException.class, () -> pedidoServiceImpl.criarPedido(request));
        verify(pedidoRepository, never()).salvarPedido(any());
    }

    /*    @Test
    void criarPedido_whenSuccessful_thenSavePedido() {
        // Preparação
        CriarPedidoRequest request = CriarPedidoRequest.builder()
                .mesaId(1L)
                .status(Status.PENDENTE)
                .observacoes("Sem cebola")
                .itens(List.of(1L, 2L))
                .build();
        // Simula que a mesa não foi encontrada

        Mesa mesa = new Mesa();
        mesa.setIdentificador("Mesa1");
        when(mesaRepository.encontrarMesaPorId(1L)).thenReturn(Optional.of(mesa));

        // Para esse cenário, o helper não deve lançar exceção
        doNothing().when(pedidoHelper).verificarPedidoAtivoNaMesa("Mesa1");

        Atendente atendente = new Atendente();
        when(atendenteService.encontraUsuarioPelaAutenticacao()).thenReturn(atendente);

        List<Prato> pratos = List.of(new Prato());
        when(pedidoRepository.pegaPratosPorId(request.getItens())).thenReturn(pratos);

        // Utilizando um captor para capturar o Pedido salvo
        ArgumentCaptor<Pedido> pedidoCaptor = ArgumentCaptor.forClass(Pedido.class);

        // Execução
        pedidoServiceImpl.criarPedido(request);

        // Verificação: confirmar que o pedido foi salvo com os dados esperados
        verify(pedidoRepository).salvarPedido(pedidoCaptor.capture());
        Pedido pedidoSalvo = pedidoCaptor.getValue();

        assertNotNull(pedidoSalvo);
        assertEquals(mesa, pedidoSalvo.getMesa());
        assertEquals(atendente, pedidoSalvo.getAtendente());
        // Dependendo da implementação de toPedido, você pode também verificar se os itens foram mapeados corretamente
        assertNotNull(pedidoSalvo.getItens());
    }*/
}
