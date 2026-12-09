package com.example.demo;

import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/inventario")
public class InventarioController {

    private final InventarioService inventarioService;

    public InventarioController(InventarioService inventarioService) {
        this.inventarioService = inventarioService;
    }

    @PostMapping
    public ResponseEntity<String> crear(@RequestBody Inventario inventario) {
        inventarioService.crear(inventario);
        return ResponseEntity.ok("Movimiento de inventario registrado correctamente");
    }

    @GetMapping
    public ResponseEntity<List<Inventario>> obtenerTodos() {
        return ResponseEntity.ok(inventarioService.obtenerTodos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Inventario> obtenerPorId(@PathVariable Integer id) {
        Inventario inventario = inventarioService.obtenerPorId(id);

        if (inventario == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(inventario);
    }

    @PutMapping("/{id}")
    public ResponseEntity<String> actualizar(
            @PathVariable Integer id,
            @RequestBody Inventario inventario) {

        int resultado = inventarioService.actualizar(id, inventario);

        if (resultado == 0) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok("Movimiento de inventario actualizado correctamente");
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> eliminar(@PathVariable Integer id) {
        int resultado = inventarioService.eliminar(id);

        if (resultado == 0) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok("Movimiento de inventario eliminado correctamente");
    }
}
