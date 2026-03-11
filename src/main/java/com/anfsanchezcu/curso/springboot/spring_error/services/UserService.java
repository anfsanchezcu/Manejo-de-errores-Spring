package com.anfsanchezcu.curso.springboot.spring_error.services;

import java.util.List;
import java.util.Optional;

import com.anfsanchezcu.curso.springboot.spring_error.models.domain.User;

public interface UserService {
  
  List<User> findAll();
  Optional<User> finById(Long id);

}
