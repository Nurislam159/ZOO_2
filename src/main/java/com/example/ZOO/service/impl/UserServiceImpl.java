package com.example.ZOO.service.impl;

import com.example.ZOO.model.dto.UserDTO;
import com.example.ZOO.model.entity.User;
import com.example.ZOO.repository.UserRepository;
import com.example.ZOO.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    @Override
    public User create(UserDTO dto) {
        User user = User.builder()
                .firstname(dto.getFirstname())
                .lastname(dto.getLastname())
                .age(dto.getAge())
                .email(dto.getEmail())
                .build();
        return userRepository.save(user);
    }

    @Override
    public User getById(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User is not found: " + id));
    }

    @Override
    public List<User> getAll() {
        return userRepository.findAll();
    }

    @Override
    public User update(Long id, UserDTO dto) {
        User user = getById(id);
        user.setFirstname(dto.getFirstname());
        user.setLastname(dto.getLastname());
        user.setAge(dto.getAge());
        user.setEmail(dto.getEmail());
        return userRepository.save(user);
    }

    @Override
    public void delete(Long id) {
        userRepository.deleteById(id);
    }
}