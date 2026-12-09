package com.example.demo;

public class InventarioValidator {

    // Validar los datos de un movimiento de inventario
    public static boolean validar(Inventario inventario) {

        // Verificar que el inventario no sea nulo
        if (inventario == null) {
            return false;
        }

        // Verificar que exista un medicamento y tenga un ID válido
        if (inventario.getMedicamento() == null
                || inventario.getMedicamento().getId() == null
                || inventario.getMedicamento().getId() <= 0) {
            return false;
        }

        // Verificar que exista un usuario y tenga un ID válido
        if (inventario.getUsuario() == null
                || inventario.getUsuario().getId() == null
                || inventario.getUsuario().getId() <= 0) {
            return false;
        }

        // Verificar el tipo de movimiento
        if (inventario.getTipoMovimiento() == null
                || inventario.getTipoMovimiento().trim().isEmpty()) {
            return false;
        }

        // Verificar que la cantidad sea mayor que cero
        if (inventario.getCantidad() == null
                || inventario.getCantidad() <= 0) {
            return false;
        }

        // Verificar la fecha del movimiento
        if (inventario.getFechaMovimiento() == null) {
            return false;
        }

        // Verificar la observación
        if (inventario.getObservacion() == null
                || inventario.getObservacion().trim().isEmpty()) {
            return false;
        }

        // Si todos los datos son correctos, retornar true
        return true;
    }
}