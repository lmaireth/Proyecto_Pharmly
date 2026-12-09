package com.example.demo;

import java.util.Map;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    // Capturar errores de validación de medicamentos
    @ExceptionHandler(InvalidMedicamentoDataException.class)
    public ResponseEntity<Map<String, String>> manejarMedicamentoInvalido(
            InvalidMedicamentoDataException exception) {

        // Crear la respuesta con el mensaje del error
        Map<String, String> respuesta = Map.of(
                "mensaje", exception.getMessage()
        );

        // Retornar el error con estado HTTP 400
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(respuesta);
    }

    // Capturar errores de validación de clientes
    @ExceptionHandler(InvalidClienteDataException.class)
    public ResponseEntity<Map<String, String>> manejarClienteInvalido(
            InvalidClienteDataException exception) {

        // Crear la respuesta con el mensaje del error
        Map<String, String> respuesta = Map.of(
                "mensaje", exception.getMessage()
        );

        // Retornar el error con estado HTTP 400
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(respuesta);
    }

    // Capturar errores de validación de usuarios
    @ExceptionHandler(InvalidUsuarioDataException.class)
    public ResponseEntity<Map<String, String>> manejarUsuarioInvalido(
            InvalidUsuarioDataException exception) {

        // Crear la respuesta con el mensaje del error
        Map<String, String> respuesta = Map.of(
                "mensaje", exception.getMessage()
        );

        // Retornar el error con estado HTTP 400
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(respuesta);
    }

    // Capturar errores de validación de inventario
    @ExceptionHandler(InvalidInventarioDataException.class)
    public ResponseEntity<Map<String, String>> manejarInventarioInvalido(
            InvalidInventarioDataException exception) {

        // Crear la respuesta con el mensaje del error
        Map<String, String> respuesta = Map.of(
                "mensaje", exception.getMessage()
        );

        // Retornar el error con estado HTTP 400
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(respuesta);
    }

    // Capturar errores de validación de ventas
    @ExceptionHandler(InvalidVentaDataException.class)
    public ResponseEntity<Map<String, String>> manejarVentaInvalida(
            InvalidVentaDataException exception) {

        // Crear la respuesta con el mensaje del error
        Map<String, String> respuesta = Map.of(
                "mensaje", exception.getMessage()
        );

        // Retornar el error con estado HTTP 400
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(respuesta);
    }

}