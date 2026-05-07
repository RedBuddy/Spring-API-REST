package com.orlando.apirest.controller;

import com.orlando.apirest.dto.ArticuloDto;
import com.orlando.apirest.service.ArticuloService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/articulos")
public class ArticuloController {

    private final ArticuloService articuloService;

    public ArticuloController(ArticuloService articuloService) {
        this.articuloService = articuloService;
    }

    // Create
    @PostMapping
    public ResponseEntity<ArticuloDto> createArticulo(@RequestBody ArticuloDto articuloDto){
        ArticuloDto savedArticulo = articuloService.createArticulo(articuloDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedArticulo);
    }

    // Get by id
    @GetMapping("/{codigo}")
    public ResponseEntity<ArticuloDto> getArticuloById(@PathVariable String codigo){
        ArticuloDto articuloDto = articuloService.getArticuloById(codigo);
        return ResponseEntity.ok(articuloDto);
    }

    // Get all
    @GetMapping
    public ResponseEntity<List<ArticuloDto>> getAllArticulos(){
        List<ArticuloDto> articulos = articuloService.getAllArticulos();
        return ResponseEntity.ok(articulos);
    }

    // Update
    @PutMapping("/{codigo}")
    public ResponseEntity<ArticuloDto> updateArticulo(@PathVariable String codigo, @RequestBody ArticuloDto articuloDto){
        ArticuloDto updatedArticulo = articuloService.updateArticulo(codigo, articuloDto);
        return ResponseEntity.ok(updatedArticulo);
    }

    // Delete
    @DeleteMapping("/{codigo}")
    public ResponseEntity<String> deleteArticulo(@PathVariable String codigo){
        articuloService.deleteArticulo(codigo);
        return ResponseEntity.ok("Articulo deleted successfully");
    }
}

