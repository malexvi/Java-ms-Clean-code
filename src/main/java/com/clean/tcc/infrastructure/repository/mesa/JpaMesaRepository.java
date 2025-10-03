package com.clean.tcc.infrastructure.repository.mesa;

import com.clean.tcc.domain.entity.Mesa;
import java.util.Optional;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface JpaMesaRepository extends CrudRepository<Mesa, Long> {
    Optional<Mesa> findByIdentificador(String identificador);
}
