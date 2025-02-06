package com.aline.tcc.service.user;

import com.aline.tcc.domain.dto.internal.UserRegistrationRequest;
import com.aline.tcc.exception.ExceptionFactory;
import com.aline.tcc.repository.user.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import static com.aline.tcc.mapper.user.UserMapper.toUser;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    @Override
    public void registerUser(UserRegistrationRequest request) {
        var user = userRepository.findByEmail(request.getEmail());

        if (user.isPresent()) {
            throw ExceptionFactory.customerAlreadyExistsException(request.getEmail());
        }
        userRepository.save(toUser(request));

    }
}
