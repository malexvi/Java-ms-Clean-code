package com.aline.tcc.application.service.mesa;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

import com.aline.tcc.application.dto.internal.MesaPedidoRegistrationRequest;
import com.aline.tcc.application.dto.internal.MesaRegistrationRequest;
import com.aline.tcc.application.service.atendente.AtendenteService;
import com.aline.tcc.config.exception.exeptions.EntityAlreadyExistsException;
import com.aline.tcc.config.exception.exeptions.ResourceNotFoundException;
import com.aline.tcc.domain.entity.Atendente;
import com.aline.tcc.domain.entity.Mesa;
import com.aline.tcc.domain.entity.Pedido;
import com.aline.tcc.domain.enums.Status;
import com.aline.tcc.domain.repository.MesaRepository;
import com.aline.tcc.domain.repository.PedidoRepository;
import com.aline.tcc.utils.MesaBuilder;
import java.util.Collections;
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
    void testCadastrarPedido_whenNotExists_thenSaveMesa() {
        Atendente atendente = new Atendente();

        List<Status> statusExcluidos = List.of(Status.CANCELADO, Status.CONCLUIDO);

        when(atendenteService.encontraUsuarioPelaAutenticacao()).thenReturn(atendente);
        when(pedidoRepository.encontraPorIdentificadorMesaEStatusNotIn(anyString(), eq(statusExcluidos)))
                .thenReturn(Collections.emptyList());

        mesaService.cadastrar(mesa);

        verify(mesaRepository).salvar(any(Mesa.class));
    }

    @Test
    void testCadastrarPedido_whenExists_thenThrowEntityAlreadyExistsException() {
        Atendente atendente = new Atendente();

        List<Status> statusExcluidos = List.of(Status.CANCELADO, Status.CONCLUIDO);

        Pedido pedidoExistente = new Pedido();
        pedidoExistente.setStatus(Status.PENDENTE);

        when(atendenteService.encontraUsuarioPelaAutenticacao()).thenReturn(atendente);
        when(pedidoRepository.encontraPorIdentificadorMesaEStatusNotIn(anyString(), eq(statusExcluidos)))
                .thenReturn(List.of(pedidoExistente));

        assertThrows(EntityAlreadyExistsException.class, () -> mesaService.cadastrar(mesa));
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
    void testEditarMesa_whenMesaNotExistsByIdentificador_thenThrowResourceNotFoundException() {
        var mesaRequest = MesaRegistrationRequest.builder().identificador("123").build();

        when(mesaRepository.encontrarPorIdentificador("123")).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> mesaService.atualizarMesa(mesaRequest));
    }

    @Test
    void testEditarMesa_whenMesaExistsByIdentificador_thenSaveMesa() {
        var mesaRequest = MesaRegistrationRequest.builder().identificador("123").build();

        when(mesaRepository.encontrarPorIdentificador("123")).thenReturn(Optional.of(new Mesa()));

        mesaService.atualizarMesa(mesaRequest);

        verify(mesaRepository).salvar(any(Mesa.class));
    }
}
