package com.example.demo;

import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class VentaService {

    private final VentaRepository ventaRepository;

    public VentaService(VentaRepository ventaRepository) {
        this.ventaRepository = ventaRepository;
    }

    // Crear venta
    public void crear(Venta venta) {

        // Validar los datos de la venta
        if (!VentaValidator.validar(venta)) {
            throw new InvalidVentaDataException(
                    "Los datos de la venta no son válidos"
            );
        }

        // Guardar la venta
        ventaRepository.crear(venta);
    }

    // Obtener todas las ventas
    public List<Venta> obtenerTodos() {
        return ventaRepository.obtenerTodos();
    }

    // Obtener venta por ID
    public Venta obtenerPorId(Integer id) {
        return ventaRepository.obtenerPorId(id);
    }

    // Actualizar venta
    public int actualizar(Integer id, Venta venta) {

        // Validar los datos de la venta
        if (!VentaValidator.validar(venta)) {
            throw new InvalidVentaDataException(
                    "Los datos de la venta no son válidos"
            );
        }

        // Actualizar la venta
        return ventaRepository.actualizar(id, venta);
    }

    // Eliminar venta
    public int eliminar(Integer id) {
        return ventaRepository.eliminar(id);
    }
}