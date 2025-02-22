package com.aline.tcc.application.service.pedido;


import com.aline.tcc.application.dto.internal.CriarPedidoRequest;
import com.aline.tcc.application.service.prato.PratoService;
import com.aline.tcc.config.exception.ExceptionFactory;
import com.aline.tcc.domain.entity.Mesa;
import com.aline.tcc.domain.entity.Pedido;
import com.aline.tcc.domain.entity.Prato;
import com.aline.tcc.domain.enums.Status;
import com.aline.tcc.domain.repository.MesaRepository;
import com.aline.tcc.domain.repository.PedidoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static com.aline.tcc.infrastructure.mapper.pedido.PedidoMapper.toPedido;

@Service
@RequiredArgsConstructor
public class PedidoServiceImpl implements PedidoService {

    private final PedidoRepository pedidoRepository;
    private final MesaRepository mesaRepository;
    private final PratoService pratoService;

    @Override
    public void criarPedido(CriarPedidoRequest criarPedidoRequest) {
        List<Status> statusExcluidos = List.of(Status.CANCELADO, Status.CONCLUIDO);

        Mesa mesa = mesaRepository.encontrarMesaPorId(criarPedidoRequest.getMesaId()).orElseThrow(
                ExceptionFactory::resourceNotFoundException
        );
        Optional<Pedido> pedido =
                pedidoRepository.encontraPorIdentificadorMesaEStatusNotIn(
                                mesa.getIdentificador(), statusExcluidos, LocalDate.now());

        pedido.ifPresent(pedidoLocal -> {
            throw ExceptionFactory.entityAlreadyExistsException("Pedido com identificador " + mesa.getIdentificador());
        });

        List<Prato>  pratos = pedidoRepository.pegaPratosPorId(criarPedidoRequest.getItens());

        var pedidoASalvar = toPedido(mesa,criarPedidoRequest,pratos);

        pedidoRepository.salvarPedido(pedidoASalvar);


    }
}
