package com.example.demo;

import java.util.List;
import org.springframework.http.HttpStatus;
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
@RequestMapping("/api/usuarios")
public class UsuarioController {

    private final UsuarioService usuarioService;

    public UsuarioController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    // Login
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest loginRequest) {

        Usuario usuario = usuarioService.iniciarSesion(
                loginRequest.getEmail(),
                loginRequest.getContraseña()
        );

        if (usuario != null) {
            return ResponseEntity.ok(
                    new LoginResponse(usuario.getEmail(), usuario.getRol())
            );
        }

        return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                .body("Correo o contraseña incorrectos");
    }

    // Crear usuario
    @PostMapping
    public ResponseEntity<Usuario> create(@RequestBody Usuario usuario) {

        usuarioService.crear(usuario);

        return ResponseEntity.status(HttpStatus.CREATED).body(usuario);
    }

    // Obtener todos los usuarios
    @GetMapping
    public List<Usuario> getAll() {
        return usuarioService.obtenerTodos();
    }

    // Obtener usuario por ID
    @GetMapping("/{id}")
    public ResponseEntity<Usuario> getById(@PathVariable Integer id) {

        Usuario usuario = usuarioService.obtenerPorId(id);

        return usuario != null
                ? ResponseEntity.ok(usuario)
                : ResponseEntity.notFound().build();
    }

    // Actualizar usuario
    @PutMapping("/{id}")
    public ResponseEntity<Usuario> update(
            @PathVariable Integer id,
            @RequestBody Usuario usuario) {

        int updated = usuarioService.actualizar(id, usuario);

        return updated > 0
                ? ResponseEntity.ok(usuario)
                : ResponseEntity.notFound().build();
    }

    // Eliminar usuario
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {

        int deleted = usuarioService.eliminar(id);

        return deleted > 0
                ? ResponseEntity.ok().build()
                : ResponseEntity.notFound().build();
    }

    // Datos para iniciar sesión
    public static class LoginRequest {

        private String email;
        private String contraseña;

        public String getEmail() {
            return email;
        }

        public void setEmail(String email) {
            this.email = email;
        }

        public String getContraseña() {
            return contraseña;
        }

        public void setContraseña(String contraseña) {
            this.contraseña = contraseña;
        }
    }

    // Respuesta del login
    public static class LoginResponse {

        private String email;
        private String rol;

        public LoginResponse(String email, String rol) {
            this.email = email;
            this.rol = rol;
        }

        public String getEmail() {
            return email;
        }

        public String getRol() {
            return rol;
        }
    }
}
