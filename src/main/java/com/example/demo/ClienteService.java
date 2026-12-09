package com.example.demo;

import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class ClienteService {

    private final ClienteRepository clienteRepository;

    public ClienteService(ClienteRepository clienteRepository) {
        this.clienteRepository = clienteRepository;
    }

    // Crear cliente
    public void crear(Cliente cliente) {

        // Validar los datos del cliente
        if (!ClienteValidator.validar(cliente)) {
            throw new InvalidClienteDataException(
                    "Los datos del cliente no son válidos"
            );
        }

        // Guardar el cliente
        clienteRepository.crear(cliente);
    }

    // Obtener todos los clientes
    public List<Cliente> obtenerTodos() {
        return clienteRepository.obtenerTodos();
    }

    // Obtener cliente por ID
    public Cliente obtenerPorId(Integer id) {
        return clienteRepository.obtenerPorId(id);
    }

    // Actualizar cliente
    public int actualizar(Integer id, Cliente cliente) {

        // Validar los datos del cliente
        if (!ClienteValidator.validar(cliente)) {
            throw new InvalidClienteDataException(
                    "Los datos del cliente no son válidos"
            );
        }

        // Actualizar el cliente
        return clienteRepository.actualizar(id, cliente);
    }

    // Eliminar cliente
    public int eliminar(Integer id) {
        return clienteRepository.eliminar(id);
    }
}