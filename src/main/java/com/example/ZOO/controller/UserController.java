package com.example.ZOO.controller;

import com.example.ZOO.model.dto.UserDTO;
import com.example.ZOO.model.entity.User;
import com.example.ZOO.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;


    @PostMapping
    public ResponseEntity<User> create(@RequestBody UserDTO dto) {

        return ResponseEntity.ok(userService.create(dto));
    }


    @GetMapping
    public ResponseEntity<List<User>> getAll() {
        return ResponseEntity.ok(userService.getAll());
    }


    @GetMapping("/{id}")
    public ResponseEntity<User> getById(@PathVariable Long id) {

        return ResponseEntity.ok(userService.getById(id));
    }


    @PutMapping("/{id}")
    public ResponseEntity<User> update(@PathVariable Long id, @RequestBody UserDTO dto) {
        return ResponseEntity.ok(userService.update(id, dto));
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        userService.delete(id);
        return ResponseEntity.noContent().build();
    }
}