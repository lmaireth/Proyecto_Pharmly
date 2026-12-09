package com.example.demo;

import java.util.List;
import org.springframework.stereotype.Repository;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.Query;

@Repository
public class UsuarioRepository {

    @PersistenceContext
    private EntityManager entityManager;

    // Crear usuario
    public void crear(Usuario usuario) {
        entityManager.persist(usuario);
    }

    // Obtener todos los usuarios
    public List<Usuario> obtenerTodos() {
        Query query = entityManager.createNativeQuery(
                "SELECT * FROM usuarios", Usuario.class);

        return query.getResultList();
    }

    // Obtener usuario por ID
    public Usuario obtenerPorId(Integer id) {
        Query query = entityManager.createNativeQuery(
                "SELECT * FROM usuarios WHERE id = :id", Usuario.class);

        query.setParameter("id", id);

        List<Usuario> resultados = query.getResultList();

        return resultados.isEmpty() ? null : resultados.get(0);
    }

    // Obtener usuario por email
    public Usuario obtenerPorEmail(String email) {
        Query query = entityManager.createNativeQuery(
                "SELECT * FROM usuarios WHERE email = :email", Usuario.class);

        query.setParameter("email", email);

        List<Usuario> resultados = query.getResultList();

        return resultados.isEmpty() ? null : resultados.get(0);
    }

    // Actualizar usuario
    public int actualizar(Integer id, Usuario usuario) {
        Query query = entityManager.createNativeQuery(
                "UPDATE usuarios SET nombres = :nombres, apellidos = :apellidos, contrasena = :contrasena, email = :email, rol = :rol WHERE id = :id");

        query.setParameter("nombres", usuario.getNombres());
        query.setParameter("apellidos", usuario.getApellidos());
        query.setParameter("contrasena", usuario.getContraseña());
        query.setParameter("email", usuario.getEmail());
        query.setParameter("rol", usuario.getRol());
        query.setParameter("id", id);

        return query.executeUpdate();
    }

    // Eliminar usuario
    public int eliminar(Integer id) {
        Query query = entityManager.createNativeQuery(
                "DELETE FROM usuarios WHERE id = :id");

        query.setParameter("id", id);

        return query.executeUpdate();
    }
}
