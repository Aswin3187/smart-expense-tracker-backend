package com.project.ExpenseTracker.service.User;

import com.project.ExpenseTracker.dto.UserDtos.UserRequestDto;
import com.project.ExpenseTracker.dto.UserDtos.UserResponseDto;
import com.project.ExpenseTracker.entity.User;
import com.project.ExpenseTracker.exception.AlreadyExistException;
import com.project.ExpenseTracker.exception.NotFoundException;
import com.project.ExpenseTracker.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@RequiredArgsConstructor
@Service
public class UserServiceImp implements UserService {

    private final UserRepository repository;
    private final ModelMapper modelMapper;
    @Override
    public UserResponseDto createUser(UserRequestDto request){
        if(repository.existsByEmail(request.getEmail())){
            throw new AlreadyExistException("User already present");
        }
        User user=modelMapper.map(request, User.class);
        user.setCreatedAt(LocalDateTime.now());
       User savedUser= repository.save(user);

        return modelMapper.map(savedUser,UserResponseDto.class);

    }
    @Override
    public List<UserResponseDto>getAllUsers(){
       return repository.findAll().stream().map(user -> modelMapper.map(user,UserResponseDto.class)).toList();
    }

    @Override
    public UserResponseDto findUserById(Long userId){
        User user= repository.findById(userId).orElseThrow(() ->
                new NotFoundException("There is no User present in this id"));

        return modelMapper.map(user,UserResponseDto.class);
    }

    private User getUserEntity(Long id){
        return repository.findById(id).orElseThrow(()->
                new NotFoundException("There is no User present in this id"));


    }

    @Override
    public UserResponseDto updateUser(UserRequestDto dto, Long userId){
       User user=getUserEntity(userId);
        if (!user.getEmail().equals(dto.getEmail())
                && repository.existsByEmail(dto.getEmail())) {
            throw new AlreadyExistException("Email already in use");
        }
       user.setName(dto.getName());
       user.setEmail(dto.getEmail());
       user.setPassword(dto.getPassword());
       User updateUser=repository.save(user);
       return modelMapper.map(updateUser,UserResponseDto.class);
    }

    @Override
    public void deleteUser(Long userId){
         User user=getUserEntity(userId);
         repository.delete(user);
    }


}
