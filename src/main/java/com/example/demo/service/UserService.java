package com.example.demo.service;

import com.example.demo.dto.UserRequestDTO;
import com.example.demo.dto.UserResponseDTO;
import com.example.demo.model.User;
import com.example.demo.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;

    public List<UserResponseDTO> getAllUsers(){
        return userRepository.findAll().stream().map(u->new UserResponseDTO(u.getId(), u.getName(), u.getEmail())).toList();
    }

    public UserResponseDTO getUserById(Long id){
        User user = userRepository.findById(id).orElseThrow(()->new RuntimeException("User not found"));

        return new UserResponseDTO(user.getId(), user.getName(), user.getEmail());
    }

    public void CreateUser(UserRequestDTO reques){
        User user = new User(null, reques.getName(), reques.getEmail());
        userRepository.save(user);
        log.info("User created successfully", reques.getName());

    }

    public void deleteUser(Long id){
        userRepository.deleteById(id);
        log.info("User deleted successfully");
    }
}
