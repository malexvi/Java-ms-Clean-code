package com.aline.tcc.domain.repository;

import com.aline.tcc.domain.entity.Pedido;
import com.aline.tcc.domain.enums.Status;
import java.util.List;

public interface PedidoRepository {

    List<Pedido> encontraPorIdentificadorMesaEStatusNotIn(String identificador, List<Status> statusExcluidos);
}
