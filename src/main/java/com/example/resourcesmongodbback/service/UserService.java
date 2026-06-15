package com.example.resourcesmongodbback.service;

import com.example.resourcesmongodbback.document.User;
import com.example.resourcesmongodbback.repository.UserRepository;
import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserService {

  @Autowired
  private UserRepository userRepository;

  public List<User> getAllUsers() {
    return userRepository.findAll();
  }

  public User saveUser(User user) {
    return userRepository.save(user);
  }

  public Optional<User> getUserById(String id) {
    return userRepository.findById(id);
  }

  public void deleteUserById(String id) {
    userRepository.deleteById(id);
  }
}
