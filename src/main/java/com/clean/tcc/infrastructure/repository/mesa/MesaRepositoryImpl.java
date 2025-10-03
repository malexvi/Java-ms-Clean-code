package com.clean.tcc.infrastructure.repository.mesa;

import com.clean.tcc.domain.entity.Mesa;
import com.clean.tcc.domain.repository.MesaRepository;
import java.util.Optional;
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

    @Override
    public Optional<Mesa> encontrarPorIdentificador(String numero) {
        return jpaMesaRepository.findByIdentificador(numero);
    }

    @Override
    public Optional<Mesa> encontrarMesaPorId(Long id) {
        return jpaMesaRepository.findById(id);
    }

    @Override
    public void remover(Mesa mesa) {
        jpaMesaRepository.delete(mesa);
    }
}
