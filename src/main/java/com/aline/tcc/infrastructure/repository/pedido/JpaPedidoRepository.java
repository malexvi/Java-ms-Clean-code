package com.aline.tcc.infrastructure.repository.pedido;

import com.aline.tcc.domain.entity.Pedido;
import com.aline.tcc.domain.enums.Status;
import java.util.Collection;
import java.util.List;
import java.util.Optional;
import org.springframework.data.repository.CrudRepository;
import org.springframework.lang.NonNull;

public interface JpaPedidoRepository extends CrudRepository<Pedido, Long> {

    @Override
    @NonNull
    Optional<Pedido> findById(@NonNull Long id);

    List<Pedido> findByMesa_IdentificadorAndStatusNotIn(String mesaIdentificador, Collection<Status> statuses);
}
