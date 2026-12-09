package com.example.demo;

public class InvalidClienteDataException extends RuntimeException {

    // Constructor que recibe el mensaje del error
    public InvalidClienteDataException(String message) {
        super(message);
    }
}
