package com.orlando.apirest.controller;

import com.orlando.apirest.dto.ClienteDto;
import com.orlando.apirest.service.ClienteService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/clientes")
public class ClienteController {

    private final ClienteService clienteService;

    public ClienteController(ClienteService clienteService) {
        this.clienteService = clienteService;
    }

    // Create
    @PostMapping
    public ResponseEntity<ClienteDto> createCliente(@RequestBody ClienteDto clienteDto){
        ClienteDto savedCliente = clienteService.createCliente(clienteDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedCliente);
    }

    // Get by id
    @GetMapping("/{codigo}")
    public ResponseEntity<ClienteDto> getClienteById(@PathVariable String codigo){
        ClienteDto clienteDto = clienteService.getClienteById(codigo);

        return ResponseEntity.ok(clienteDto);
    }

    // Get all
    @GetMapping
    public ResponseEntity<List<ClienteDto>> getAllClientes(){
        List<ClienteDto> clientes = clienteService.getAllClientes();
        return ResponseEntity.ok(clientes);
    }

    // Update
    @PutMapping("/{codigo}")
    public ResponseEntity<ClienteDto> updateCliente(@PathVariable String codigo, @RequestBody ClienteDto clienteDto){
        ClienteDto updatedCliente = clienteService.updateCliente(codigo, clienteDto);
        return ResponseEntity.ok(updatedCliente);
    }

    // Delete
    @DeleteMapping("/{codigo}")
    public ResponseEntity<String> deleteUser(@PathVariable String codigo){
        clienteService.deleteCliente(codigo);
        return ResponseEntity.ok("Cliente deleted successfully");
    }
}
