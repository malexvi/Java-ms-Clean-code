package com.aline.tcc.infrastructure.repository;

import com.aline.tcc.domain.entity.Mesa;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MesaRepository extends CrudRepository<Mesa, Long> {}
