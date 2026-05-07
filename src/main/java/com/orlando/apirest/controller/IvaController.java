package com.orlando.apirest.controller;

import com.orlando.apirest.dto.IvaDto;
import com.orlando.apirest.service.IvaService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/ivas")
public class IvaController {

    private final IvaService ivaService;

    public IvaController(IvaService ivaService) {
        this.ivaService = ivaService;
    }

    // Create
    @PostMapping
    public ResponseEntity<IvaDto> createIva(@RequestBody IvaDto ivaDto){
        IvaDto savedIva = ivaService.createIva(ivaDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedIva);
    }

    // Get by id
    @GetMapping("/{codigo}")
    public ResponseEntity<IvaDto> getIvaById(@PathVariable String codigo){
        IvaDto ivaDto = ivaService.getIvaById(codigo);
        return ResponseEntity.ok(ivaDto);
    }

    // Get all
    @GetMapping
    public ResponseEntity<List<IvaDto>> getAllIvas(){
        List<IvaDto> ivas = ivaService.getAllIvas();
        return ResponseEntity.ok(ivas);
    }

    // Update
    @PutMapping("/{codigo}")
    public ResponseEntity<IvaDto> updateIva(@PathVariable String codigo, @RequestBody IvaDto ivaDto){
        IvaDto updatedIva = ivaService.updateIva(codigo, ivaDto);
        return ResponseEntity.ok(updatedIva);
    }

    // Delete
    @DeleteMapping("/{codigo}")
    public ResponseEntity<String> deleteIva(@PathVariable String codigo){
        ivaService.deleteIva(codigo);
        return ResponseEntity.ok("Iva deleted successfully");
    }
}


