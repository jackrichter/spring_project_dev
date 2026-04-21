package com.udemy.spring_project.exception;

public class UserNotFoundException extends RuntimeException{

    public UserNotFoundException(Long id) {
        super("User with id " + id + " not found");
    }
}
