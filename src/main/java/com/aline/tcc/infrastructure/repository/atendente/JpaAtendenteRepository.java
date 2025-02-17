package com.aline.tcc.infrastructure.repository.atendente;

import com.aline.tcc.domain.entity.Atendente;
import java.util.Optional;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

/*Lembrando que, como JpaUsuarioRepository herda de CrudRepository, o Spring AUTOMATICAMENTE
 * Cria a implementação concreta da ‘interface’ em tempo de execução
 *
 * O @Repository aqui é OPCIONAL porque o Spring Data JPA já reconhece essa 'interface' como
 * repositorio*/
@Repository
public interface JpaAtendenteRepository extends CrudRepository<Atendente, Long> {

    Optional<Atendente> findByEmail(String email);
}
