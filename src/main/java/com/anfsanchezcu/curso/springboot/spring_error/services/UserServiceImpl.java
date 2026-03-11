package com.anfsanchezcu.curso.springboot.spring_error.services;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.anfsanchezcu.curso.springboot.spring_error.models.domain.User;

@Service
public class UserServiceImpl implements UserService {

  private List<User> users;

  public UserServiceImpl() {
    this.users = new ArrayList<>();
    users.add(new User(1L, "Andres", "Sanchez"));
    users.add(new User(2L, "Daniel", "Calderon"));
    users.add(new User(3L, "Paola", "Rodriguez"));
    users.add(new User(4L, "Carlos", "Gomez"));
    users.add(new User(5L, "Maria", "Lopez"));
  }

  @Override
  public List<User> findAll() {
    return null;
  }

  @Override
  public Optional<User> finById(Long id) {
    User user = users.stream().filter(u -> u.getId().equals(id)).findFirst().orElse(null);
    return Optional.ofNullable(user);  
  }

}
