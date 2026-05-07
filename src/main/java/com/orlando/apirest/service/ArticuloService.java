package com.orlando.apirest.service;

import com.orlando.apirest.dto.ArticuloDto;

import java.util.List;

public interface ArticuloService {
    ArticuloDto createArticulo(ArticuloDto articuloDto);

    ArticuloDto getArticuloById(String codigo);

    List<ArticuloDto> getAllArticulos();

    ArticuloDto updateArticulo(String codigo, ArticuloDto articuloDto);

    ArticuloDto deleteArticulo(String codigo);
}

