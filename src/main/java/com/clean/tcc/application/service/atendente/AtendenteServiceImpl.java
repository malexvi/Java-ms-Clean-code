package com.clean.tcc.application.service.atendente;

import static com.clean.tcc.infrastructure.mapper.usuario.UsuarioMapper.toUser;

import com.clean.tcc.application.dto.internal.AtendenteRegistrationRequest;
import com.clean.tcc.config.exception.ExceptionFactory;
import com.clean.tcc.domain.entity.Atendente;
import com.clean.tcc.domain.repository.AtendenteRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AtendenteServiceImpl implements AtendenteService {

    private final AtendenteRepository atendenteRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void salvarAtendente(AtendenteRegistrationRequest request) {
        atendenteRepository.encontraPorEmail(request.getEmail()).ifPresent(user -> {
            throw ExceptionFactory.entityAlreadyExistsException(request.getEmail());
        });
        request.setPassword(passwordEncoder.encode(request.getPassword()));

        atendenteRepository.salvar(toUser(request));
    }

    public Atendente getUserByEmail(String email) {
        return atendenteRepository.encontraPorEmail(email).orElseThrow(ExceptionFactory::resourceNotFoundException);
    }

    public Atendente encontraUsuarioPelaAutenticacao() {
        var authentication = SecurityContextHolder.getContext().getAuthentication();
        var userId = Long.parseLong(authentication.getName());
        return getUserById(userId);
    }

    public Atendente getUserById(long userId) {
        return atendenteRepository.encontrarPorId(userId).orElseThrow(ExceptionFactory::resourceNotFoundException);
    }
}
