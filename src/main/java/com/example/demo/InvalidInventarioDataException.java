package com.example.demo;

public class InvalidInventarioDataException extends RuntimeException {

    // Constructor que recibe el mensaje del error
    public InvalidInventarioDataException(String message) {
        super(message);
    }
}

