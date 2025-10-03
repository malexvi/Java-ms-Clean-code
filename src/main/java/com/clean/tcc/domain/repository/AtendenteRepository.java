package com.clean.tcc.domain.repository;

import com.clean.tcc.domain.entity.Atendente;
import java.util.Optional;

public interface AtendenteRepository {

    Optional<Atendente> encontraPorEmail(String email);

    void salvar(Atendente atendente);

    Optional<Atendente> encontrarPorId(Long id);
}
