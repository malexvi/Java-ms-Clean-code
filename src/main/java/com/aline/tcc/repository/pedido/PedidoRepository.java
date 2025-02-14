package com.aline.tcc.repository.pedido;

import com.aline.tcc.domain.entity.Pedido;
import java.util.List;
import java.util.Optional;
import org.springframework.data.repository.CrudRepository;
import org.springframework.lang.NonNull;

public interface PedidoRepository extends CrudRepository<Pedido, Long> {

    @Override
    @NonNull
    Optional<Pedido> findById(@NonNull Long id);

    Optional<List<Pedido>> findByUsuarioIdAndMesaIdentificador(Long usuarioId, String mesaIdentificador);
}
