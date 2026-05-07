package com.orlando.apirest.controller;

import com.orlando.apirest.dto.DetalleFacturaDto;
import com.orlando.apirest.service.DetalleFacturaService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/detalle-facturas")
public class DetalleFacturaController {

    private final DetalleFacturaService detalleFacturaService;

    public DetalleFacturaController(DetalleFacturaService detalleFacturaService) {
        this.detalleFacturaService = detalleFacturaService;
    }

    // Create
    @PostMapping
    public ResponseEntity<DetalleFacturaDto> createDetalleFactura(@RequestBody DetalleFacturaDto detalleFacturaDto){
        DetalleFacturaDto savedDetalleFactura = detalleFacturaService.createDetalleFactura(detalleFacturaDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedDetalleFactura);
    }

    // Get by id
    @GetMapping("/{id}")
    public ResponseEntity<DetalleFacturaDto> getDetalleFacturaById(@PathVariable Integer id){
        DetalleFacturaDto detalleFacturaDto = detalleFacturaService.getDetalleFacturaById(id);
        return ResponseEntity.ok(detalleFacturaDto);
    }

    // Get all
    @GetMapping
    public ResponseEntity<List<DetalleFacturaDto>> getAllDetalleFacturas(){
        List<DetalleFacturaDto> detalleFacturas = detalleFacturaService.getAllDetalleFacturas();
        return ResponseEntity.ok(detalleFacturas);
    }

    // Update
    @PutMapping("/{id}")
    public ResponseEntity<DetalleFacturaDto> updateDetalleFactura(@PathVariable Integer id, @RequestBody DetalleFacturaDto detalleFacturaDto){
        DetalleFacturaDto updatedDetalleFactura = detalleFacturaService.updateDetalleFactura(id, detalleFacturaDto);
        return ResponseEntity.ok(updatedDetalleFactura);
    }

    // Delete
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteDetalleFactura(@PathVariable Integer id){
        detalleFacturaService.deleteDetalleFactura(id);
        return ResponseEntity.ok("DetalleFactura deleted successfully");
    }
}

