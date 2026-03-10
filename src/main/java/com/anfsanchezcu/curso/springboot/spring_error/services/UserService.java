package com.anfsanchezcu.curso.springboot.spring_error.services;

import java.util.List;

import com.anfsanchezcu.curso.springboot.spring_error.models.domain.User;

public interface UserService {
  
  List<User> findAll();
  User finById(Long id);

}
