package com.example.demo;

import java.util.List;
import org.springframework.stereotype.Repository;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.Query;
import jakarta.transaction.Transactional;

@Repository
public class ClienteRepository {

    @PersistenceContext
    private EntityManager entityManager;

    @Transactional
    public void crear(Cliente cliente) {
        entityManager.persist(cliente);
    }

    public List<Cliente> obtenerTodos() {
        Query query = entityManager.createNativeQuery(
                "SELECT * FROM clientes", Cliente.class
        );

        return query.getResultList();
    }

    public Cliente obtenerPorId(Integer id) {
        Query query = entityManager.createNativeQuery(
                "SELECT * FROM clientes WHERE id = :id", Cliente.class
        );

        query.setParameter("id", id);

        List<Cliente> resultados = query.getResultList();

        if (resultados.isEmpty()) {
            return null;
        }

        return resultados.get(0);
    }

    @Transactional
    public int actualizar(Integer id, Cliente cliente) {
        Query query = entityManager.createNativeQuery(
                "UPDATE clientes SET " +
                        "tipo_documento = :tipoDocumento, " +
                        "numero_documento = :numeroDocumento, " +
                        "nombres = :nombres, " +
                        "apellidos = :apellidos, " +
                        "telefono = :telefono, " +
                        "email = :email, " +
                        "direccion = :direccion " +
                        "WHERE id = :id"
        );

        query.setParameter("id", id);
        query.setParameter("tipoDocumento", cliente.getTipoDocumento());
        query.setParameter("numeroDocumento", cliente.getNumeroDocumento());
        query.setParameter("nombres", cliente.getNombres());
        query.setParameter("apellidos", cliente.getApellidos());
        query.setParameter("telefono", cliente.getTelefono());
        query.setParameter("email", cliente.getEmail());
        query.setParameter("direccion", cliente.getDireccion());

        return query.executeUpdate();
    }

    @Transactional
    public int eliminar(Integer id) {
        Query query = entityManager.createNativeQuery(
                "DELETE FROM clientes WHERE id = :id"
        );

        query.setParameter("id", id);

        return query.executeUpdate();
    }
}
