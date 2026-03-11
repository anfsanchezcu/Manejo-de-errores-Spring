package com.anfsanchezcu.curso.springboot.spring_error.exceptions;

public class UserNotFoundException extends RuntimeException {

  public UserNotFoundException(String mesagge){
    super(mesagge);
  }
}
