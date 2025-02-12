package com.aline.tcc.repository.prato;

import com.aline.tcc.domain.entity.Prato;
import java.util.Optional;
import org.springframework.data.repository.CrudRepository;

public interface PratoRepository extends CrudRepository<Prato, Long> {

    Optional<Prato> findByName(String name);
}
