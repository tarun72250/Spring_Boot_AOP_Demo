package com.example.demo.mapper;

import com.example.demo.dto.CreateUserDto;
import com.example.demo.dto.UpdateUserDto;
import com.example.demo.dto.UserResponseDto;
import com.example.demo.model.User;
import org.springframework.stereotype.Component;

@Component
public class UserMapper {
    
    public UserResponseDto toUserResponseDto(User user) {
        if (user == null) {
            return null;
        }
        
        return new UserResponseDto(
            user.getId(),
            user.getFirstName(),
            user.getLastName(),
            user.getEmail(),
            user.getPhoneNumber(),
            user.getCreatedAt(),
            user.getUpdatedAt()
        );
    }
    
    public User toUser(CreateUserDto createUserDto) {
        if (createUserDto == null) {
            return null;
        }
        
        return new User(
            createUserDto.getFirstName(),
            createUserDto.getLastName(),
            createUserDto.getEmail(),
            createUserDto.getPhoneNumber()
        );
    }
    
    public void updateUserFromDto(UpdateUserDto updateUserDto, User user) {
        if (updateUserDto == null || user == null) {
            return;
        }
        
        if (updateUserDto.getFirstName() != null) {
            user.setFirstName(updateUserDto.getFirstName());
        }
        
        if (updateUserDto.getLastName() != null) {
            user.setLastName(updateUserDto.getLastName());
        }
        
        if (updateUserDto.getEmail() != null) {
            user.setEmail(updateUserDto.getEmail());
        }
        
        if (updateUserDto.getPhoneNumber() != null) {
            user.setPhoneNumber(updateUserDto.getPhoneNumber());
        }
    }
}
