package com.example.demo;

import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class InventarioService {

    private final InventarioRepository inventarioRepository;

    public InventarioService(InventarioRepository inventarioRepository) {
        this.inventarioRepository = inventarioRepository;
    }

    // Crear movimiento de inventario
    public void crear(Inventario inventario) {

        // Validar los datos del movimiento
        if (!InventarioValidator.validar(inventario)) {
            throw new InvalidInventarioDataException(
                    "Los datos del movimiento de inventario no son válidos"
            );
        }

        // Guardar el movimiento
        inventarioRepository.crear(inventario);
    }

    // Obtener todos los movimientos
    public List<Inventario> obtenerTodos() {
        return inventarioRepository.obtenerTodos();
    }

    // Obtener movimiento por ID
    public Inventario obtenerPorId(Integer id) {
        return inventarioRepository.obtenerPorId(id);
    }

    // Actualizar movimiento
    public int actualizar(Integer id, Inventario inventario) {

        // Validar los datos del movimiento
        if (!InventarioValidator.validar(inventario)) {
            throw new InvalidInventarioDataException(
                    "Los datos del movimiento de inventario no son válidos"
            );
        }

        // Actualizar el movimiento
        return inventarioRepository.actualizar(id, inventario);
    }

    // Eliminar movimiento
    public int eliminar(Integer id) {
        return inventarioRepository.eliminar(id);
    }
}
