package com.example.demo;

public class InvalidUsuarioDataException extends RuntimeException {

    // Constructor que recibe el mensaje del error
    public InvalidUsuarioDataException(String message) {
        super(message);
    }
}