package com.clean.tcc.infrastructure.repository.pedido;

import com.clean.tcc.application.dto.internal.ResumoPedidosResponse;
import com.clean.tcc.domain.entity.Pedido;
import com.clean.tcc.domain.entity.Prato;
import com.clean.tcc.domain.enums.Status;
import com.clean.tcc.domain.repository.PedidoRepository;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

@Repository
@RequiredArgsConstructor
public class PedidoRepositoryImpl implements PedidoRepository {

    private final JpaPedidoRepository jpaPedidoRepository;

    @Override
    public Optional<Pedido> encontraPorIdentificadorMesaEStatusNotIn(
            String identificador, List<Status> statusExcluidos, LocalDate dataPedido) {
        return jpaPedidoRepository.findByMesa_IdentificadorAndStatusNotInAndDataPedido(
                identificador, statusExcluidos, dataPedido);
    }

    @Override
    public void salvarPedido(Pedido pedido) {
        jpaPedidoRepository.save(pedido);
    }

    @Override
    public List<Prato> pegaPratosPorId(List<Long> ids) {
        return jpaPedidoRepository.findPratosByIds(ids);
    }

    @Override
    public List<ResumoPedidosResponse> gerarResumoPedidos() {
        return jpaPedidoRepository.gerarResumoPedidosPorDia();
    }
}
