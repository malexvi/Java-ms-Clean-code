package com.aline.tcc.infrastructure.repository.pedido;

import com.aline.tcc.domain.entity.Pedido;
import com.aline.tcc.domain.enums.Status;
import com.aline.tcc.domain.repository.PedidoRepository;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

@Repository
@RequiredArgsConstructor
public class PedidoRepositoryImpl implements PedidoRepository {

    private final JpaPedidoRepository jpaPedidoRepository;

    @Override
    public List<Pedido> encontraPorIdentificadorMesaEStatusNotIn(String identificador, List<Status> statusExcluidos) {
        return jpaPedidoRepository.findByMesa_IdentificadorAndStatusNotIn(identificador, statusExcluidos);
    }
}
