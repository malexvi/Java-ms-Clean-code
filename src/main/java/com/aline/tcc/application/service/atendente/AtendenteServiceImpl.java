package com.aline.tcc.application.service.atendente;

import static com.aline.tcc.infrastructure.mapper.usuario.UsuarioMapper.toUser;

import com.aline.tcc.application.dto.internal.AtendenteRegistrationRequest;
import com.aline.tcc.config.exception.ExceptionFactory;
import com.aline.tcc.domain.entity.Atendente;
import com.aline.tcc.domain.repository.AtendenteRepository;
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
