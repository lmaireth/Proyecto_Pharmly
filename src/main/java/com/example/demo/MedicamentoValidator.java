package com.example.demo;

public class MedicamentoValidator {

    // Validar los datos de un medicamento
    public static boolean validar(Medicamento medicamento) {

        // Verificar que el medicamento no sea nulo
        if (medicamento == null) {
            return false;
        }

        // Verificar que el nombre no sea nulo ni esté vacío
        if (medicamento.getNombre() == null
                || medicamento.getNombre().trim().isEmpty()) {
            return false;
        }

        // Verificar que la descripción no sea nula ni esté vacía
        if (medicamento.getDescripcion() == null
                || medicamento.getDescripcion().trim().isEmpty()) {
            return false;
        }

        // Verificar que el precio sea mayor que cero
        if (medicamento.getPrecio() == null
                || medicamento.getPrecio() <= 0) {
            return false;
        }

        // Verificar que la cantidad no sea negativa
        if (medicamento.getCantidad() == null
                || medicamento.getCantidad() < 0) {
            return false;
        }

        // Si todos los datos son correctos, retornar true
        return true;
    }
}

