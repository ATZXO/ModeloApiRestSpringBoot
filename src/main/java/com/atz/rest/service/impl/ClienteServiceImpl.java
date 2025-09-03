package com.atz.rest.service.impl;

import com.atz.rest.entities.Cliente;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import com.atz.rest.repository.ClienteRepository;
import com.atz.rest.service.ClienteService;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ClienteServiceImpl implements ClienteService {

    private final ClienteRepository clienteRepository;

    @Override
    public List<Cliente> findAll() {
        return clienteRepository.findAll();
    }

    @Override
    public Optional<Cliente> findById(Long id) {
        return clienteRepository.findById(id);
    }

    @Override
    public void save(Cliente cliente) {
        clienteRepository.save(cliente);
    }

    @Override
    public Cliente actualizarCliente(Cliente cliente) {
        Cliente clienteActual = clienteRepository.findById(cliente.getId()).orElse(null);
        if (clienteActual != null) {
            clienteActual.setNombre(cliente.getNombre());
            clienteActual.setApellido(cliente.getApellido());
            clienteActual.setEdad(cliente.getEdad());
            return clienteRepository.save(clienteActual);
        }
        return null;
    }

    @Override
    public void delete(Long id) {
        clienteRepository.deleteById(id);
    }
}
