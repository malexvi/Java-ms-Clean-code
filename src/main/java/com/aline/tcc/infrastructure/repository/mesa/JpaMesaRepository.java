package com.aline.tcc.infrastructure.repository.mesa;

import com.aline.tcc.domain.entity.Mesa;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface JpaMesaRepository extends CrudRepository<Mesa, Long> {}
