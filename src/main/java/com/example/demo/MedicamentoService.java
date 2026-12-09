package com.example.demo;

import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class MedicamentoService {

    private final MedicamentoRepository medicamentoRepository;

    public MedicamentoService(MedicamentoRepository medicamentoRepository) {
        this.medicamentoRepository = medicamentoRepository;
    }

    // Crear medicamento
    public void crear(Medicamento medicamento) {

        // Validar los datos del medicamento
        if (!MedicamentoValidator.validar(medicamento)) {
            throw new InvalidMedicamentoDataException(
                    "Los datos del medicamento no son válidos"
            );
        }

        // Guardar el medicamento
        medicamentoRepository.crear(medicamento);
    }

    // Obtener todos los medicamentos
    public List<Medicamento> obtenerTodos() {
        return medicamentoRepository.obtenerTodos();
    }

    // Obtener medicamento por ID
    public Medicamento obtenerPorId(Integer id) {
        return medicamentoRepository.obtenerPorId(id);
    }

    // Actualizar medicamento
    public int actualizar(Integer id, Medicamento medicamento) {

        // Validar los datos del medicamento
        if (!MedicamentoValidator.validar(medicamento)) {
            throw new InvalidMedicamentoDataException(
                    "Los datos del medicamento no son válidos"
            );
        }

        // Actualizar el medicamento
        return medicamentoRepository.actualizar(id, medicamento);
    }

    // Eliminar medicamento
    public int eliminar(Integer id) {
        return medicamentoRepository.eliminar(id);
    }
}