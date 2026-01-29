package com.escrow.backend.module.user.service;

import com.escrow.backend.common.exception.ApiException;
import com.escrow.backend.common.exception.ResourceNotFoundException;
import com.escrow.backend.module.user.dto.CreateUserRequestDto;
import com.escrow.backend.module.user.dto.UpdateUserRequestDto;
import com.escrow.backend.module.user.dto.UserResponseDto;
import com.escrow.backend.module.user.model.UserEntity;
import com.escrow.backend.module.user.repository.UserRepository;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserService(UserRepository userRepository,PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public UserResponseDto create(CreateUserRequestDto dto) {


        UserEntity user = new UserEntity(
                dto.email(),
                dto.fullName(),
                passwordEncoder.encode(dto.password()),
                dto.role(),
                dto.enabled()
        );

        UserEntity saved = userRepository.save(user);

        return toResponseDto(saved);
    }

    public List<UserResponseDto> getAll() {
        return userRepository.findAll().stream().map(this::toResponseDto).toList();
    }

    public UserResponseDto getById(UUID id) {
        return toResponseDto(userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("USER_NOT_FOUND")));
    }

    public UserResponseDto update(UUID id, UpdateUserRequestDto dto) {
        UserEntity user = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("USER_NOT_FOUND"));

        user.setFullName(dto.fullName());
        return toResponseDto(userRepository.save(user));
    }

    public void delete(UUID id) {
        UserEntity user = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("USER_NOT_FOUND"));
        userRepository.delete(user);
    }

    private UserResponseDto toResponseDto(UserEntity user) {
        return new UserResponseDto(
                user.getId(),
                user.getEmail(),
                user.getFullName()
        );
    }
}
