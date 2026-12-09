package com.example.demo;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/medicamentos")
public class MedicamentoController {

    private final MedicamentoService medicamentoService;

    public MedicamentoController(MedicamentoService medicamentoService) {
        this.medicamentoService = medicamentoService;
    }

    // Crear medicamento
    @PostMapping
    public ResponseEntity<Medicamento> create(@RequestBody Medicamento medicamento) {
        medicamentoService.crear(medicamento);
        return ResponseEntity.ok(medicamento);
    }

    // Obtener todos los medicamentos
    @GetMapping
    public List<Medicamento> getAll() {
        return medicamentoService.obtenerTodos();
    }

    // Obtener medicamento por ID
    @GetMapping("/{id}")
    public ResponseEntity<Medicamento> getById(@PathVariable Integer id) {
        Medicamento medicamento = medicamentoService.obtenerPorId(id);

        return medicamento != null
                ? ResponseEntity.ok(medicamento)
                : ResponseEntity.notFound().build();
    }

    // Actualizar medicamento
    @PutMapping("/{id}")
    public ResponseEntity<Medicamento> update(
            @PathVariable Integer id,
            @RequestBody Medicamento medicamento) {

        int updated = medicamentoService.actualizar(id, medicamento);

        return updated > 0
                ? ResponseEntity.ok(medicamento)
                : ResponseEntity.notFound().build();
    }

    // Eliminar medicamento
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        int deleted = medicamentoService.eliminar(id);

        return deleted > 0
                ? ResponseEntity.ok().build()
                : ResponseEntity.notFound().build();
    }
}
