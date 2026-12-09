package com.example.demo;

public class ClienteValidator {

    // Validar los datos de un cliente
    public static boolean validar(Cliente cliente) {

        // Verificar que el cliente no sea nulo
        if (cliente == null) {
            return false;
        }

        // Verificar el tipo de documento
        if (cliente.getTipoDocumento() == null
                || cliente.getTipoDocumento().trim().isEmpty()) {
            return false;
        }

        // Verificar el número de documento
        if (cliente.getNumeroDocumento() == null
                || cliente.getNumeroDocumento().trim().isEmpty()) {
            return false;
        }

        // Verificar los nombres
        if (cliente.getNombres() == null
                || cliente.getNombres().trim().isEmpty()) {
            return false;
        }

        // Verificar los apellidos
        if (cliente.getApellidos() == null
                || cliente.getApellidos().trim().isEmpty()) {
            return false;
        }

        // Verificar el teléfono
        if (cliente.getTelefono() == null
                || cliente.getTelefono().trim().isEmpty()) {
            return false;
        }

        // Verificar el correo electrónico
        if (cliente.getEmail() == null
                || !cliente.getEmail().contains("@")) {
            return false;
        }

        // Verificar la dirección
        if (cliente.getDireccion() == null
                || cliente.getDireccion().trim().isEmpty()) {
            return false;
        }

        // Si todos los datos son correctos, retornar true
        return true;
    }
}
