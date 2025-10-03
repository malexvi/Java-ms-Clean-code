package com.clean.tcc.application.service.pedido;

import static com.clean.tcc.infrastructure.mapper.pedido.PedidoMapper.toPedido;

import com.clean.tcc.application.dto.internal.CriarPedidoRequest;
import com.clean.tcc.application.dto.internal.ResumoPedidosResponse;
import com.clean.tcc.application.service.atendente.AtendenteService;
import com.clean.tcc.config.exception.ExceptionFactory;
import com.clean.tcc.domain.entity.Atendente;
import com.clean.tcc.domain.entity.Mesa;
import com.clean.tcc.domain.entity.Pedido;
import com.clean.tcc.domain.entity.Prato;
import com.clean.tcc.domain.repository.MesaRepository;
import com.clean.tcc.domain.repository.PedidoRepository;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PedidoServiceImpl implements PedidoService {

    private final PedidoRepository pedidoRepository;
    private final MesaRepository mesaRepository;
    private final AtendenteService atendenteService;
    private final PedidoHelper pedidoHelper;

    @Override
    public void criarPedido(CriarPedidoRequest criarPedidoRequest) {

        Atendente atendente = atendenteService.encontraUsuarioPelaAutenticacao();

        Mesa mesa = mesaRepository
                .encontrarMesaPorId(criarPedidoRequest.getMesaId())
                .orElseThrow(ExceptionFactory::resourceNotFoundException);

        pedidoHelper.verificarPedidoAtivoNaMesa(mesa.getIdentificador());

        List<Prato> pratos = pedidoRepository.pegaPratosPorId(criarPedidoRequest.getItens());

        Pedido pedidoASalvar = toPedido(mesa, criarPedidoRequest, pratos, atendente);

        pedidoRepository.salvarPedido(pedidoASalvar);
    }

    @Override
    public List<ResumoPedidosResponse> resumoDeProdutosDoDia() {
        return pedidoRepository.gerarResumoPedidos();
    }
}
