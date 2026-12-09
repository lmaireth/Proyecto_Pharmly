package com.example.demo;

import java.util.List;
import org.springframework.stereotype.Repository;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.Query;
import jakarta.transaction.Transactional;

@Repository
public class VentaRepository {

    @PersistenceContext
    private EntityManager entityManager;

    @Transactional
    public void crear(Venta venta) {
        entityManager.persist(venta);
    }

    public List<Venta> obtenerTodos() {
        Query query = entityManager.createNativeQuery(
                "SELECT * FROM ventas", Venta.class
        );

        return query.getResultList();
    }

    public Venta obtenerPorId(Integer id) {
        Query query = entityManager.createNativeQuery(
                "SELECT * FROM ventas WHERE id = :id", Venta.class
        );

        query.setParameter("id", id);

        List<Venta> resultados = query.getResultList();

        if (resultados.isEmpty()) {
            return null;
        }

        return resultados.get(0);
    }

    @Transactional
    public int actualizar(Integer id, Venta venta) {
        Query query = entityManager.createNativeQuery(
                "UPDATE ventas SET id_usuario = :idUsuario, " +
                        "id_cliente = :idCliente, " +
                        "id_medicamento = :idMedicamento, " +
                        "fecha_venta = :fechaVenta, " +
                        "cantidad = :cantidad " +
                        "WHERE id = :id"
        );

        query.setParameter("id", id);
        query.setParameter("idUsuario", venta.getIdUsuario());
        query.setParameter("idCliente", venta.getIdCliente());
        query.setParameter("idMedicamento", venta.getIdMedicamento());
        query.setParameter("fechaVenta", venta.getFechaVenta());
        query.setParameter("cantidad", venta.getCantidad());

        return query.executeUpdate();
    }

    @Transactional
    public int eliminar(Integer id) {
        Query query = entityManager.createNativeQuery(
                "DELETE FROM ventas WHERE id = :id"
        );

        query.setParameter("id", id);

        return query.executeUpdate();
    }
}
