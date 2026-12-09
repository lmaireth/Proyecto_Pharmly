package com.example.demo;

public class UsuarioValidator {

    // Validar los datos generales de un usuario
    public static boolean validarDatos(Usuario usuario) {

        // Verificar que el usuario no sea nulo
        if (usuario == null) {
            return false;
        }

        // Verificar los nombres
        if (usuario.getNombres() == null
                || usuario.getNombres().trim().isEmpty()) {
            return false;
        }

        // Verificar los apellidos
        if (usuario.getApellidos() == null
                || usuario.getApellidos().trim().isEmpty()) {
            return false;
        }

        // Verificar el correo electrónico
        if (usuario.getEmail() == null
                || !usuario.getEmail().contains("@")
                || !usuario.getEmail().contains(".")) {
            return false;
        }

        // Si los datos son correctos, retornar true
        return true;
    }

    // Validar la contraseña al registrar un usuario
    public static boolean validarContraseña(String contraseña) {

        // Verificar que la contraseña no sea nula ni esté vacía
        if (contraseña == null || contraseña.trim().isEmpty()) {
            return false;
        }

        // Si la contraseña es correcta, retornar true
        return true;
    }
}