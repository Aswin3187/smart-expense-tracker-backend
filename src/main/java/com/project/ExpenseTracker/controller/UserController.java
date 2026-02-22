package com.project.ExpenseTracker.controller;

import com.project.ExpenseTracker.dto.UserDtos.UserRequestDto;
import com.project.ExpenseTracker.dto.UserDtos.UserResponseDto;
import com.project.ExpenseTracker.service.User.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("${api.prefix}/users")
public class UserController {
    private final UserService userService;

    @PostMapping
    public ResponseEntity<UserResponseDto>createUser(@Valid @RequestBody UserRequestDto request){
        UserResponseDto response=userService.createUser(request);

        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<UserResponseDto>>getAllUsers(){
        return ResponseEntity.ok(userService.getAllUsers());
    }

    @GetMapping("/{id}")
    public ResponseEntity<UserResponseDto>getUserById(@PathVariable Long id){
        return ResponseEntity.ok(userService.findUserById(id));
    }

    @PutMapping("{id}")
    public ResponseEntity<UserResponseDto>updateUser(@RequestBody UserRequestDto request,
                                                     @PathVariable Long id){
        return ResponseEntity.ok(userService.updateUser(request,id));
    }

    @DeleteMapping("{id}")
    public ResponseEntity<Void>deleteUser(@PathVariable Long id){
        userService.deleteUser(id);
        return ResponseEntity.noContent().build();
    }
}
