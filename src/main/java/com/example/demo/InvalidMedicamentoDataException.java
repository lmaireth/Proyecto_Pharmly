package com.example.demo;

public class InvalidMedicamentoDataException extends RuntimeException {

    // Constructor que recibe el mensaje del error
    public InvalidMedicamentoDataException(String message) {
        super(message);
    }
}
