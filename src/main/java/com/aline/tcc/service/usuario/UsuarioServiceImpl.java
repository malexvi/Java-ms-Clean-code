package com.aline.tcc.service.usuario;

import static com.aline.tcc.mapper.usuario.UsuarioMapper.toUser;

import com.aline.tcc.domain.dto.internal.UserRegistrationRequest;
import com.aline.tcc.domain.entity.Usuario;
import com.aline.tcc.exception.ExceptionFactory;
import com.aline.tcc.repository.usuario.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UsuarioServiceImpl implements UsuarioService {

    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void registerUser(UserRegistrationRequest request) {
        usuarioRepository.findByEmail(request.getEmail()).ifPresent(user -> {
            throw ExceptionFactory.entityAlreadyExistsException(request.getEmail());
        });
        request.setPassword(passwordEncoder.encode(request.getPassword()));

        usuarioRepository.save(toUser(request));
    }

    public Usuario getUserByEmail(String email) {
        return usuarioRepository.findByEmail(email).orElseThrow(ExceptionFactory::resourceNotFoundException);
    }

    public Usuario encontraUsuarioPelaAutenticacao() {
        var authentication = SecurityContextHolder.getContext().getAuthentication();
        var userId = Long.parseLong(authentication.getName());
        return getUserById(userId);
    }

    public Usuario getUserById(long userId) {
        return usuarioRepository.findById(userId).orElseThrow(ExceptionFactory::resourceNotFoundException);
    }
}
