package com.aline.tcc.infrastructure.repository.pedido;

import com.aline.tcc.domain.entity.Pedido;
import com.aline.tcc.domain.entity.Prato;
import com.aline.tcc.domain.enums.Status;

import java.time.LocalDate;
import java.util.Collection;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.lang.NonNull;

public interface JpaPedidoRepository extends CrudRepository<Pedido, Long> {

    @Override
    @NonNull
    Optional<Pedido> findById(@NonNull Long id);

    Optional<Pedido> findByMesa_IdentificadorAndStatusNotInAndDataPedido(String mesaIdentificador, Collection<Status> statuses, LocalDate dataPedido);

    // 🍽️ Busca todos os pratos com base na lista de IDs de itens do pedido
    @Query("SELECT i.prato FROM Pedido p JOIN p.itens i WHERE i.idItemPedido IN :ids")
    List<Prato> findPratosByItemIds(List<Long> ids);
}
