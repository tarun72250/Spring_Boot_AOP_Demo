package com.example.demo.service;

import com.example.demo.aspect.Loggable;
import com.example.demo.dto.CreateUserDto;
import com.example.demo.dto.UpdateUserDto;
import com.example.demo.dto.UserResponseDto;
import com.example.demo.exception.DuplicateResourceException;
import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.mapper.UserMapper;
import com.example.demo.model.User;
import com.example.demo.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class UserService {
    
    private final UserRepository userRepository;
    private final UserMapper userMapper;
    
    @Autowired
    public UserService(UserRepository userRepository, UserMapper userMapper) {
        this.userRepository = userRepository;
        this.userMapper = userMapper;
    }
    
    public UserResponseDto createUser(CreateUserDto createUserDto) {
        if (userRepository.existsByEmail(createUserDto.getEmail())) {
            throw new DuplicateResourceException("User with email " + createUserDto.getEmail() + " already exists");
        }
        
        User user = userMapper.toUser(createUserDto);
        User savedUser = userRepository.save(user);
        
        return userMapper.toUserResponseDto(savedUser);
    }
    
    @Transactional(readOnly = true)
    public UserResponseDto getUserById(Long id) {
        User user = userRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + id));
        
        return userMapper.toUserResponseDto(user);
    }
    
    @Transactional(readOnly = true)
    public UserResponseDto getUserByEmail(String email) {
        User user = userRepository.findByEmail(email)
            .orElseThrow(() -> new ResourceNotFoundException("User not found with email: " + email));
        
        return userMapper.toUserResponseDto(user);
    }
    
    @Transactional(readOnly = true)
    public List<UserResponseDto> getAllUsers() {
        List<User> users = userRepository.findAll();
        return users.stream()
            .map(userMapper::toUserResponseDto)
            .collect(Collectors.toList());
    }
    
    public UserResponseDto updateUser(Long id, UpdateUserDto updateUserDto) {
        User existingUser = userRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + id));
        
        if (updateUserDto.getEmail() != null && !updateUserDto.getEmail().equals(existingUser.getEmail())) {
            if (userRepository.existsByEmail(updateUserDto.getEmail())) {
                throw new DuplicateResourceException("User with email " + updateUserDto.getEmail() + " already exists");
            }
        }
        
        userMapper.updateUserFromDto(updateUserDto, existingUser);
        User updatedUser = userRepository.save(existingUser);
        
        return userMapper.toUserResponseDto(updatedUser);
    }
    
    @Loggable(value = "Delete User", logParams = true, logResult = false)
    public void deleteUser(Long id) {
        User user = userRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + id));
        
        userRepository.delete(user);
    }
    
    @Transactional(readOnly = true)
    public boolean userExists(Long id) {
        return userRepository.existsById(id);
    }
    
    @Transactional(readOnly = true)
    public long getUserCount() {
        return userRepository.count();
    }
}
