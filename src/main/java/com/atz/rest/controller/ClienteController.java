package com.atz.rest.controller;

import com.atz.rest.controller.dto.ClienteDTO;
import com.atz.rest.entities.Cliente;
import lombok.RequiredArgsConstructor;
import org.springframework.core.io.ResourceLoader;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.atz.rest.service.ClienteService;

import java.net.URI;
import java.net.URISyntaxException;
import java.util.List;
import java.util.Optional;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/clientes")
public class ClienteController {

    private final ClienteService clienteService;
    private final ResourceLoader resourceLoader;

    @GetMapping("/find/{id}")
    public ResponseEntity<?> findById(@PathVariable Long id) {
        Optional<Cliente> clienteOptional = clienteService.findById(id);

        if(clienteOptional.isPresent()) {
            Cliente cliente = clienteOptional.get();
            ClienteDTO clienteDTO = ClienteDTO.builder()
                    .id(cliente.getId())
                    .nombre(cliente.getNombre())
                    .apellido(cliente.getApellido())
                    .edad(cliente.getEdad())
                    .build();

            return ResponseEntity.ok(clienteDTO);
        }
        return ResponseEntity.notFound().build();
    }

    @GetMapping("/find/all")
    public ResponseEntity<?> findAll() {
        List<ClienteDTO> clienteDTOList = clienteService.findAll()
                .stream()
                .map(cliente -> ClienteDTO.builder()
                        .id(cliente.getId())
                        .nombre(cliente.getNombre())
                        .apellido(cliente.getApellido())
                        .edad(cliente.getEdad())
                        .build())
                .toList();
        return ResponseEntity.ok(clienteDTOList);
    }

    @PostMapping("/save")
    public ResponseEntity<?> save(@RequestBody ClienteDTO clienteDTO) throws URISyntaxException {
        if(clienteDTO.getNombre() == null || clienteDTO.getApellido() == null || clienteDTO.getEdad() == null) {
            return ResponseEntity.badRequest().build();
        }

        Cliente cliente = Cliente.builder()
                .id(clienteDTO.getId())
                .nombre(clienteDTO.getNombre())
                .apellido(clienteDTO.getApellido())
                .edad(clienteDTO.getEdad())
                .build();

        clienteService.save(cliente);

        return ResponseEntity.created(new URI("api/clientes/save")).build();
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateCliente(@PathVariable Long id, @RequestBody ClienteDTO clienteDTO) {
        Optional<Cliente> clienteOptional = clienteService.findById(id);

        if(clienteOptional.isPresent()) {
            Cliente cliente = clienteOptional.get();
            cliente.setNombre(clienteDTO.getNombre());
            cliente.setApellido(clienteDTO.getApellido());
            cliente.setEdad(clienteDTO.getEdad());

            clienteService.save(cliente);

            return ResponseEntity.ok("Actualizado");
        }
        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteCliente(@PathVariable Long id) {
        Optional<Cliente> clienteOptional = clienteService.findById(id);

        if(clienteOptional.isPresent()) {
            clienteService.delete(id);
            return ResponseEntity.ok("Eliminado");
        }
        return ResponseEntity.badRequest().build();
    }
}
