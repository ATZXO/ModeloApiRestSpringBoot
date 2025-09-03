package com.atz.rest.service;

import com.atz.rest.entities.Cliente;

import java.util.List;
import java.util.Optional;

public interface ClienteService {
    List<Cliente> findAll();
    Optional<Cliente> findById(Long id);
    void save(Cliente cliente);
    Cliente actualizarCliente(Cliente cliente);
    void delete(Long id);
}
