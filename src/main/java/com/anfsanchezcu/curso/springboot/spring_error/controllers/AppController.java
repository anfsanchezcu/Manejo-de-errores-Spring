package com.anfsanchezcu.curso.springboot.spring_error.controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AppController {

  @GetMapping("/app")
  public String index() {
    int value = 10 / 0;
    return "ok 200";
  }
}
