package com.anfsanchezcu.curso.springboot.spring_error.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.anfsanchezcu.curso.springboot.spring_error.exceptions.UserNotFoundException;
import com.anfsanchezcu.curso.springboot.spring_error.models.domain.User;
import com.anfsanchezcu.curso.springboot.spring_error.services.UserService;

@RestController
@RequestMapping("/app")
public class AppController {

  @Autowired
  private UserService userService;
  
  @GetMapping
  public String index() {
    // int value = 10 / 0;
    int value = Integer.parseInt("10x");
    System.out.println(value);
    return "ok 200";
  }

  @GetMapping("/show/{id}")
  public User show(@PathVariable(name = "id") Long id) {
    User user = userService.finById(id).orElseThrow(()->new UserNotFoundException("Error el usuario no existe"));
    return user;
  }
}
