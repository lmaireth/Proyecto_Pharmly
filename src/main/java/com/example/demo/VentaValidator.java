package com.example.demo;

public class VentaValidator {

    // Validar los datos de una venta
    public static boolean validar(Venta venta) {

        // Verificar que la venta no sea nula
        if (venta == null) {
            return false;
        }

        // Verificar que exista un usuario válido
        if (venta.getIdUsuario() == null || venta.getIdUsuario() <= 0) {
            return false;
        }

        // Verificar que exista un cliente válido
        if (venta.getIdCliente() == null || venta.getIdCliente() <= 0) {
            return false;
        }

        // Verificar que exista un medicamento válido
        if (venta.getIdMedicamento() == null || venta.getIdMedicamento() <= 0) {
            return false;
        }

        // Verificar que la fecha de venta no sea nula
        if (venta.getFechaVenta() == null) {
            return false;
        }

        // Verificar que la cantidad sea mayor que cero
        if (venta.getCantidad() == null || venta.getCantidad() <= 0) {
            return false;
        }

        // Si todos los datos son correctos, retornar true
        return true;
    }
}
