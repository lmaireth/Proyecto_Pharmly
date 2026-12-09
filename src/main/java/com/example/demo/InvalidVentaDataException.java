package com.example.demo;

public class InvalidVentaDataException extends RuntimeException {

    // Constructor que recibe el mensaje del error
    public InvalidVentaDataException(String message) {
        super(message);
    }
}
