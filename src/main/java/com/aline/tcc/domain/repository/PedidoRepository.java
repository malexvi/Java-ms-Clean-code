package com.aline.tcc.domain.repository;

import com.aline.tcc.domain.entity.Pedido;
import com.aline.tcc.domain.entity.Prato;
import com.aline.tcc.domain.enums.Status;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.OptionalInt;

public interface PedidoRepository {

    Optional<Pedido> encontraPorIdentificadorMesaEStatusNotIn(String identificador, List<Status> statusExcluidos, LocalDate dataPedido);

    void salvarPedido(Pedido pedido);

    List<Prato> pegaPratosPorId(List<Long>ids);
}
