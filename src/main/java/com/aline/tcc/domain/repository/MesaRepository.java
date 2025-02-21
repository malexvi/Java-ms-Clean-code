package com.aline.tcc.domain.repository;

import com.aline.tcc.domain.entity.Mesa;
import java.util.Optional;

public interface MesaRepository {

    void salvar(Mesa mesa);

    Optional<Mesa> encontrarPorIdentificador(String numero);

    Optional<Mesa> encontrarMesaPorId(Long id);

    void remover(Mesa mesa);
}
