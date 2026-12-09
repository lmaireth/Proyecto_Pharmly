package com.example.demo;

import java.util.List;
import org.springframework.stereotype.Repository;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.Query;

@Repository
public class MedicamentoRepository {

    @PersistenceContext
    private EntityManager entityManager;

    // Crear medicamento
    public void crear(Medicamento medicamento) {
        entityManager.persist(medicamento);
    }

    // Obtener todos los medicamentos
    public List<Medicamento> obtenerTodos() {
        Query query = entityManager.createNativeQuery(
                "SELECT * FROM medicamentos", Medicamento.class);

        return query.getResultList();
    }

    // Obtener medicamento por ID
    public Medicamento obtenerPorId(Integer id) {
        Query query = entityManager.createNativeQuery(
                "SELECT * FROM medicamentos WHERE id = :id", Medicamento.class);

        query.setParameter("id", id);

        List<Medicamento> resultados = query.getResultList();

        return resultados.isEmpty() ? null : resultados.get(0);
    }

    // Actualizar medicamento
    public int actualizar(Integer id, Medicamento medicamento) {
        Query query = entityManager.createNativeQuery(
                "UPDATE medicamentos SET nombre = :nombre, descripcion = :descripcion, precio = :precio, cantidad = :cantidad WHERE id = :id");

        query.setParameter("nombre", medicamento.getNombre());
        query.setParameter("descripcion", medicamento.getDescripcion());
        query.setParameter("precio", medicamento.getPrecio());
        query.setParameter("cantidad", medicamento.getCantidad());
        query.setParameter("id", id);

        return query.executeUpdate();
    }

    // Eliminar medicamento
    public int eliminar(Integer id) {
        Query query = entityManager.createNativeQuery(
                "DELETE FROM medicamentos WHERE id = :id");

        query.setParameter("id", id);

        return query.executeUpdate();
    }
}
