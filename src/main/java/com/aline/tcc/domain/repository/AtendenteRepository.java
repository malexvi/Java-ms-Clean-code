package com.aline.tcc.domain.repository;

import com.aline.tcc.domain.entity.Atendente;

import java.util.Optional;

public interface AtendenteRepository {

    Optional<Atendente> encontraPorEmail(String email);

    void salvar(Atendente atendente);

    Optional<Atendente> encontrarPorId(Long id);
}
