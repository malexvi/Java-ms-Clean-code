package com.clean.tcc.infrastructure.repository.pedido;

import com.clean.tcc.application.dto.internal.ResumoPedidosResponse;
import com.clean.tcc.domain.entity.Pedido;
import com.clean.tcc.domain.entity.Prato;
import com.clean.tcc.domain.enums.Status;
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

    Optional<Pedido> findByMesa_IdentificadorAndStatusNotInAndDataPedido(
            String mesaIdentificador, Collection<Status> statuses, LocalDate dataPedido);

    @Query("SELECT p FROM Prato p WHERE p.id IN :ids")
    List<Prato> findPratosByIds(List<Long> ids);

    @Query(
            """
                SELECT new com.clean.tcc.application.dto.internal.ResumoPedidosResponse(
                    p.dataPedido, COUNT(p), SUM(p.precoTotal))
                FROM Pedido p
                GROUP BY p.dataPedido
                ORDER BY p.dataPedido DESC
            """)
    List<ResumoPedidosResponse> gerarResumoPedidosPorDia();
}
