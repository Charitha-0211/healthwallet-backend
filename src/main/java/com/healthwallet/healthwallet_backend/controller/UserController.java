package com.healthwallet.healthwallet_backend.controller;

import com.healthwallet.healthwallet_backend.entity.User;
import com.healthwallet.healthwallet_backend.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;
import java.util.List;
import com.healthwallet.healthwallet_backend.dto.LoginDTO;

@RestController
@RequestMapping("/api/users")
public class UserController {

    @Autowired
    private UserService userService;

    // Create User
   @PostMapping
public User createUser(@Valid @RequestBody User user) {
    return userService.saveUser(user);
}
@PostMapping("/login")
public String loginUser(@RequestBody LoginDTO loginDTO) {
    return userService.loginUser(loginDTO);
}

    // Get All Users
    @GetMapping
    public List<User> getAllUsers() {
        return userService.getAllUsers();
    }

    // Get User By ID
    @GetMapping("/{id}")
    public User getUserById(@PathVariable Long id) {
        return userService.getUserById(id);
    }

    // Update User
    @PutMapping("/{id}")
public User updateUser(@PathVariable Long id, @Valid @RequestBody User user) {
    return userService.updateUser(id, user);
}

    // Delete User
    @DeleteMapping("/{id}")
    public String deleteUser(@PathVariable Long id) {
        return userService.deleteUser(id);
    }
}