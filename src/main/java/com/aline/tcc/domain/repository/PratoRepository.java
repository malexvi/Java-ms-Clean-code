package com.aline.tcc.domain.repository;

import com.aline.tcc.domain.entity.Prato;
import java.util.Optional;

public interface PratoRepository {

    Optional<Prato> encontrarPorNome(String nome);

    void salvar(Prato prato);

    void salvarTodos(Iterable<Prato> pratos);

    Optional<Prato> encontraPorId(Long id);

    void deletar(Prato prato);
}
