package com.example.demo;

import java.util.List;
import org.springframework.stereotype.Repository;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.Query;
import jakarta.transaction.Transactional;

@Repository
public class InventarioRepository {

    @PersistenceContext
    private EntityManager entityManager;

    @Transactional
    public void crear(Inventario inventario) {
        entityManager.persist(inventario);
    }

    public List<Inventario> obtenerTodos() {
        Query query = entityManager.createNativeQuery(
                "SELECT * FROM inventario", Inventario.class
        );

        return query.getResultList();
    }

    public Inventario obtenerPorId(Integer id) {
        Query query = entityManager.createNativeQuery(
                "SELECT * FROM inventario WHERE id = :id",
                Inventario.class
        );

        query.setParameter("id", id);

        List<Inventario> resultados = query.getResultList();

        if (resultados.isEmpty()) {
            return null;
        }

        return resultados.get(0);
    }

    @Transactional
    public int actualizar(Integer id, Inventario inventario) {
        Query query = entityManager.createNativeQuery(
                "UPDATE inventario SET " +
                        "id_medicamento = :idMedicamento, " +
                        "id_usuario = :idUsuario, " +
                        "tipo_movimiento = :tipoMovimiento, " +
                        "cantidad = :cantidad, " +
                        "fecha_movimiento = :fechaMovimiento, " +
                        "observacion = :observacion " +
                        "WHERE id = :id"
        );

        query.setParameter("id", id);
        query.setParameter(
                "idMedicamento", inventario.getMedicamento().getId()
        );
        query.setParameter(
                "idUsuario", inventario.getUsuario().getId()
        );
        query.setParameter(
                "tipoMovimiento", inventario.getTipoMovimiento()
        );
        query.setParameter("cantidad", inventario.getCantidad());
        query.setParameter(
                "fechaMovimiento", inventario.getFechaMovimiento()
        );
        query.setParameter("observacion", inventario.getObservacion());

        return query.executeUpdate();
    }

    @Transactional
    public int eliminar(Integer id) {
        Query query = entityManager.createNativeQuery(
                "DELETE FROM inventario WHERE id = :id"
        );

        query.setParameter("id", id);

        return query.executeUpdate();
    }
}
