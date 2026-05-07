package com.orlando.apirest.controller;

import com.orlando.apirest.dto.VendedorDto;
import com.orlando.apirest.service.VendedorService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/vendedores")
public class VendedorController {

    private final VendedorService vendedorService;

    public VendedorController(VendedorService vendedorService) {
        this.vendedorService = vendedorService;
    }

    // Create
    @PostMapping
    public ResponseEntity<VendedorDto> createVendedor(@RequestBody VendedorDto vendedorDto){
        VendedorDto savedVendedor = vendedorService.createVendedor(vendedorDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedVendedor);
    }

    // Get by id
    @GetMapping("/{codigo}")
    public ResponseEntity<VendedorDto> getVendedorById(@PathVariable String codigo){
        VendedorDto vendedorDto = vendedorService.getVendedorById(codigo);
        return ResponseEntity.ok(vendedorDto);
    }

    // Get all
    @GetMapping
    public ResponseEntity<List<VendedorDto>> getAllVendedores(){
        List<VendedorDto> vendedores = vendedorService.getAllVendedores();
        return ResponseEntity.ok(vendedores);
    }

    // Update
    @PutMapping("/{codigo}")
    public ResponseEntity<VendedorDto> updateVendedor(@PathVariable String codigo, @RequestBody VendedorDto vendedorDto){
        VendedorDto updatedVendedor = vendedorService.updateVendedor(codigo, vendedorDto);
        return ResponseEntity.ok(updatedVendedor);
    }

    // Delete
    @DeleteMapping("/{codigo}")
    public ResponseEntity<String> deleteVendedor(@PathVariable String codigo){
        vendedorService.deleteVendedor(codigo);
        return ResponseEntity.ok("Vendedor deleted successfully");
    }
}
