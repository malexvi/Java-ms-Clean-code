package com.aline.tcc.infrastructure.repository.atendente;

import com.aline.tcc.domain.entity.Atendente;
import com.aline.tcc.domain.repository.AtendenteRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/* Aqui precisamos do @Repository, porque o Spring precisa registrar essa classe como um
 * componente gerenciado*/
@Repository
@RequiredArgsConstructor
public class AtendenteRepositoryImpl implements AtendenteRepository {

    private final JpaUsuarioRepository jpaUsuarioRepository;

    @Override
    public Optional<Atendente> encontraPorEmail(String email) {
        return jpaUsuarioRepository.findByEmail(email);
    }

    @Override
    public void salvar(Atendente atendente) {
        jpaUsuarioRepository.save(atendente);
    }

    @Override
    public Optional<Atendente> encontrarPorId(Long id) {
        return jpaUsuarioRepository.findById(id);
    }
}
