package com.orlando.apirest.mapper;

import com.orlando.apirest.dto.ArticuloDto;
import com.orlando.apirest.entity.Articulo;
import org.springframework.stereotype.Component;

@Component
public class ArticuloMapper {

    public ArticuloDto toDto(Articulo articulo){
        return new ArticuloDto(articulo.getCodigo(), articulo.getDescripcion(), articulo.getPrecio_unitario());
    }

    public Articulo toEntity(ArticuloDto articuloDto){
        return new Articulo(articuloDto.codigo(), articuloDto.descripcion(),articuloDto.precio_unitario());
    }
}
