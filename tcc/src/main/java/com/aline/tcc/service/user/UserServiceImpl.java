package com.aline.tcc.service.user;

import com.aline.tcc.domain.dto.internal.UserRegistrationRequest;
import com.aline.tcc.domain.entity.User;
import com.aline.tcc.exception.ExceptionFactory;
import com.aline.tcc.repository.user.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import static com.aline.tcc.mapper.user.UserMapper.toUser;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void registerUser(UserRegistrationRequest request) {
        userRepository.findByEmail(request.getEmail()).ifPresent(user -> {
            throw ExceptionFactory.entityAlreadyExistsException(request.getEmail());
        });
        request.setPassword(passwordEncoder.encode(request.getPassword()));

        userRepository.save(toUser(request));
    }

    public User getUserByEmail(String email) {
        return userRepository.findByEmail(email)
                .orElseThrow(ExceptionFactory::resourceNotFoundException);
    }
}
