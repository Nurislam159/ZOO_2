package com.example.ZOO.service;

import com.example.ZOO.model.dto.UserDTO;
import com.example.ZOO.model.entity.User;

import java.util.List;

public interface UserService {

    User create(UserDTO dto);

    User getById(Long id);

    List<User> getAll();

    User update(Long id, UserDTO dto);

    void delete(Long id);
}
