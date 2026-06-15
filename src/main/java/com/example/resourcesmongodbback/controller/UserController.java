package com.example.resourcesmongodbback.controller;

import com.example.resourcesmongodbback.document.User;
import com.example.resourcesmongodbback.service.UserService;
import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@CrossOrigin(origins = "http://localhost:4200")
@RestController
@RequestMapping("api/v1/users")
public class UserController {

  @Autowired
  private UserService userService;

  @PostMapping
  public User saveUser(@RequestBody User user) {
    return userService.saveUser(user);
  }

  @GetMapping
  public List<User> getAllUsers() {
    return userService.getAllUsers();
  }

  @GetMapping("{id}")
  public Optional<User> getUserById(@PathVariable("id") String id) {
    return userService.getUserById(id);
  }

  @DeleteMapping("{id}")
  public void deleteUserById(@PathVariable("id") String id) {
    userService.deleteUserById(id);
  }
}
