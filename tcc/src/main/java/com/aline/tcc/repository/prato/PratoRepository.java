package com.aline.tcc.repository.prato;

import com.aline.tcc.domain.entity.Prato;
import org.springframework.data.repository.CrudRepository;

import java.util.Optional;

public interface PratoRepository extends CrudRepository<Prato, Long> {

    Optional<Prato> findByName(String name);
}
