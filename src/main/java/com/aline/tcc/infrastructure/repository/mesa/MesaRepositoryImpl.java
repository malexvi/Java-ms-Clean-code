package com.aline.tcc.infrastructure.repository.mesa;

import com.aline.tcc.domain.entity.Mesa;
import com.aline.tcc.domain.repository.MesaRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Repository;

@Repository
@AllArgsConstructor
public class MesaRepositoryImpl implements MesaRepository {

    private final JpaMesaRepository jpaMesaRepository;

    @Override
    public void salvar(Mesa mesa) {
        jpaMesaRepository.save(mesa);
    }
}
