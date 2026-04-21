package com.udemy.spring_project.exception;

public class UserNotValidException extends RuntimeException{

    public UserNotValidException() {
        super("User can't be created");
    }
}
