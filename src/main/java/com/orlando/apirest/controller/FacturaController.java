package com.orlando.apirest.controller;

import com.orlando.apirest.dto.FacturaDto;
import com.orlando.apirest.service.FacturaService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/facturas")
public class FacturaController {

    private final FacturaService facturaService;

    public FacturaController(FacturaService facturaService) {
        this.facturaService = facturaService;
    }

    // Create
    @PostMapping
    public ResponseEntity<FacturaDto> createFactura(@RequestBody FacturaDto facturaDto){
        FacturaDto savedFactura = facturaService.createFactura(facturaDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedFactura);
    }

    // Get by id
    @GetMapping("/{folio}")
    public ResponseEntity<FacturaDto> getFacturaById(@PathVariable String folio){
        FacturaDto facturaDto = facturaService.getFacturaById(folio);
        return ResponseEntity.ok(facturaDto);
    }

    // Get all
    @GetMapping
    public ResponseEntity<List<FacturaDto>> getAllFacturas(){
        List<FacturaDto> facturas = facturaService.getAllFacturas();
        return ResponseEntity.ok(facturas);
    }

    // Update
    @PutMapping("/{folio}")
    public ResponseEntity<FacturaDto> updateFactura(@PathVariable String folio, @RequestBody FacturaDto facturaDto){
        FacturaDto updatedFactura = facturaService.updateFactura(folio, facturaDto);
        return ResponseEntity.ok(updatedFactura);
    }

    // Delete
    @DeleteMapping("/{folio}")
    public ResponseEntity<String> deleteFactura(@PathVariable String folio){
        facturaService.deleteFactura(folio);
        return ResponseEntity.ok("Factura deleted successfully");
    }
}

