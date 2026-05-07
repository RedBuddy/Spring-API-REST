package com.orlando.apirest.service.impl;

import com.orlando.apirest.dto.ArticuloDto;
import com.orlando.apirest.entity.Articulo;
import com.orlando.apirest.exception.ResourceNotFoundException;
import com.orlando.apirest.mapper.ArticuloMapper;
import com.orlando.apirest.repository.ArticuloRepository;
import com.orlando.apirest.service.ArticuloService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ArticuloServiceImpl implements ArticuloService {
    private final ArticuloRepository articuloRepository;
    private final ArticuloMapper articuloMapper;

    public ArticuloServiceImpl(ArticuloRepository articuloRepository, ArticuloMapper articuloMapper){
        this.articuloRepository = articuloRepository;
        this.articuloMapper = articuloMapper;
    }

    @Override
    public ArticuloDto createArticulo(ArticuloDto articuloDto) {
        Articulo articulo = articuloMapper.toEntity(articuloDto);
        Articulo savedArticulo = articuloRepository.save(articulo);

        return articuloMapper.toDto(savedArticulo);
    }

    @Override
    public ArticuloDto getArticuloById(String codigo) {
        Articulo articulo = articuloRepository.findById(codigo).orElseThrow(()-> new ResourceNotFoundException("Articulo no encontrado con codigo:"+ codigo));

        return articuloMapper.toDto(articulo);
    }

    @Override
    public List<ArticuloDto> getAllArticulos() {
        List<Articulo> articulos = articuloRepository.findAll();
        return articulos.stream().map(articuloMapper::toDto).toList();
    }

    @Override
    public ArticuloDto updateArticulo(String codigo, ArticuloDto articuloDto) {
        Articulo articulo = articuloRepository.findById(codigo).orElseThrow(()-> new  ResourceNotFoundException("Articulo no encontrado con codigo:"+ codigo));

        articulo.setDescripcion(articuloDto.descripcion());
        articulo.setPrecio_unitario(articuloDto.precio_unitario());

        Articulo updatedArticulo = articuloRepository.save(articulo);

        return articuloMapper.toDto(updatedArticulo);
    }

    @Override
    public ArticuloDto deleteArticulo(String codigo) {
        Articulo articulo = articuloRepository.findById(codigo).orElseThrow(()-> new  ResourceNotFoundException("Articulo no encontrado con codigo:"+ codigo));

        articuloRepository.deleteById(codigo);
        return null;
    }
}

