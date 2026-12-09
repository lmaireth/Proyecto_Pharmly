package com.example.demo;

import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.security.crypto.password.PasswordEncoder;

@Service
@Transactional
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;

    public UsuarioService(UsuarioRepository usuarioRepository,
                          PasswordEncoder passwordEncoder) {
        this.usuarioRepository = usuarioRepository;
        this.passwordEncoder = passwordEncoder;
    }

    // Crear usuario
    public void crear(Usuario usuario) {

        // Validar los datos generales del usuario
        if (!UsuarioValidator.validarDatos(usuario)) {
            throw new InvalidUsuarioDataException(
                    "Los datos del usuario no son válidos"
            );
        }

        // Validar la contraseña
        if (!UsuarioValidator.validarContraseña(usuario.getContraseña())) {
            throw new InvalidUsuarioDataException(
                    "La contraseña del usuario es obligatoria"
            );
        }

        // Encriptar la contraseña
        usuario.setContraseña(
                passwordEncoder.encode(usuario.getContraseña())
        );

        // Guardar el usuario
        usuarioRepository.crear(usuario);
    }

    // Obtener todos los usuarios
    public List<Usuario> obtenerTodos() {
        return usuarioRepository.obtenerTodos();
    }

    // Obtener usuario por ID
    public Usuario obtenerPorId(Integer id) {
        return usuarioRepository.obtenerPorId(id);
    }

    // Iniciar sesión
    public Usuario iniciarSesion(String email, String contraseña) {

        Usuario usuario = usuarioRepository.obtenerPorEmail(email);

        if (usuario != null && passwordEncoder.matches(
                contraseña, usuario.getContraseña())) {
            return usuario;
        }

        return null;
    }

    // Actualizar usuario
    public int actualizar(Integer id, Usuario usuario) {

        // Validar los datos generales del usuario
        if (!UsuarioValidator.validarDatos(usuario)) {
            throw new InvalidUsuarioDataException(
                    "Los datos del usuario no son válidos"
            );
        }

        // Verificar si se envió una contraseña nueva
        if (usuario.getContraseña() != null
                && !usuario.getContraseña().isBlank()) {

            // Encriptar la nueva contraseña
            usuario.setContraseña(
                    passwordEncoder.encode(usuario.getContraseña())
            );

        } else {

            // Buscar el usuario existente
            Usuario usuarioExistente = usuarioRepository.obtenerPorId(id);

            // Verificar si existe el usuario
            if (usuarioExistente == null) {
                return 0;
            }

            // Conservar la contraseña anterior
            usuario.setContraseña(usuarioExistente.getContraseña());
        }

        // Actualizar el usuario
        return usuarioRepository.actualizar(id, usuario);
    }

    // Eliminar usuario
    public int eliminar(Integer id) {
        return usuarioRepository.eliminar(id);
    }
}