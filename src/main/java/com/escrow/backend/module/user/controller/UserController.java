package com.escrow.backend.module.user.controller;

import com.escrow.backend.common.response.ApiResponse;
import com.escrow.backend.module.user.dto.CreateUserRequestDto;
import com.escrow.backend.module.user.dto.UpdateUserRequestDto;
import com.escrow.backend.module.user.dto.UserResponseDto;
import com.escrow.backend.module.user.service.UserService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping
    public ApiResponse<UserResponseDto> create(@Valid @RequestBody CreateUserRequestDto dto) {
        return ApiResponse.success(userService.create(dto));
    }

    @GetMapping("/{id}")
    public ApiResponse<UserResponseDto> getById(@PathVariable UUID id) {
        return ApiResponse.success(userService.getById(id));
    }

    @GetMapping
    public ApiResponse<List<UserResponseDto>> getAll() {
        return ApiResponse.success(userService.getAll());
    }

    @PutMapping("/{id}")
    public ApiResponse<UserResponseDto> update(
            @PathVariable UUID id,
            @Valid @RequestBody UpdateUserRequestDto dto) {

        return ApiResponse.success(userService.update(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable UUID id) {
        userService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
