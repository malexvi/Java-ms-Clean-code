package com.clean.tcc.infrastructure.repository.prato;

import com.clean.tcc.domain.entity.Prato;
import com.clean.tcc.domain.repository.PratoRepository;
import java.util.Optional;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Repository;

@Repository
@AllArgsConstructor
public class PratoRepositoryImpl implements PratoRepository {

    private final JpaPratoRepository jpaPratoRepository;

    @Override
    public Optional<Prato> encontrarPorNome(String nome) {
        return jpaPratoRepository.findByName(nome);
    }

    @Override
    public void salvar(Prato prato) {
        jpaPratoRepository.save(prato);
    }

    @Override
    public void salvarTodos(Iterable<Prato> pratos) {
        jpaPratoRepository.saveAll(pratos);
    }

    @Override
    public Optional<Prato> encontraPorId(Long id) {
        return jpaPratoRepository.findById(id);
    }

    @Override
    public void deletar(Prato prato) {
        jpaPratoRepository.delete(prato);
    }
}
