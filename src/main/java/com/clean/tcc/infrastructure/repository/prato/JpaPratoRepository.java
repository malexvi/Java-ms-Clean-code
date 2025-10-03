package com.clean.tcc.infrastructure.repository.prato;

import com.clean.tcc.domain.entity.Prato;
import java.util.Collection;
import java.util.List;
import java.util.Optional;
import org.springframework.data.repository.CrudRepository;

public interface JpaPratoRepository extends CrudRepository<Prato, Long> {

    Optional<Prato> findByName(String name);

    List<Prato> findByNameIn(Collection<String> names);
}
