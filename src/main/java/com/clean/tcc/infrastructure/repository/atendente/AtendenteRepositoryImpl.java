package com.clean.tcc.infrastructure.repository.atendente;

import com.clean.tcc.domain.entity.Atendente;
import com.clean.tcc.domain.repository.AtendenteRepository;
import java.util.Optional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

/* Aqui precisamos do @Repository, porque o Spring precisa registrar essa classe como um
 * componente gerenciado*/
@Repository
@RequiredArgsConstructor
public class AtendenteRepositoryImpl implements AtendenteRepository {

    private final JpaAtendenteRepository jpaAtendenteRepository;

    @Override
    public Optional<Atendente> encontraPorEmail(String email) {
        return jpaAtendenteRepository.findByEmail(email);
    }

    @Override
    public void salvar(Atendente atendente) {
        jpaAtendenteRepository.save(atendente);
    }

    @Override
    public Optional<Atendente> encontrarPorId(Long id) {
        return jpaAtendenteRepository.findById(id);
    }
}
