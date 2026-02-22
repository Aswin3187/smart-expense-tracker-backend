package com.project.ExpenseTracker.service.User;

import com.project.ExpenseTracker.dto.UserDtos.UserRequestDto;
import com.project.ExpenseTracker.dto.UserDtos.UserResponseDto;

import java.util.List;

public interface UserService {
    public UserResponseDto createUser(UserRequestDto dto);

    UserResponseDto findUserById(Long id);
    UserResponseDto updateUser(UserRequestDto dto, Long userId);
    void deleteUser(Long userId);
    List<UserResponseDto>getAllUsers();
}
