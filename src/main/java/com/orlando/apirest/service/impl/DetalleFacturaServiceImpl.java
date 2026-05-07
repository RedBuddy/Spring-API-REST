package com.orlando.apirest.service.impl;

import com.orlando.apirest.dto.DetalleFacturaDto;
import com.orlando.apirest.entity.DetalleFactura;
import com.orlando.apirest.entity.Factura;
import com.orlando.apirest.entity.Articulo;
import com.orlando.apirest.exception.ResourceNotFoundException;
import com.orlando.apirest.mapper.DetalleFacturaMapper;
import com.orlando.apirest.repository.DetalleFacturaRepository;
import com.orlando.apirest.repository.FacturaRepository;
import com.orlando.apirest.repository.ArticuloRepository;
import com.orlando.apirest.service.DetalleFacturaService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DetalleFacturaServiceImpl implements DetalleFacturaService {
    private final DetalleFacturaRepository detalleFacturaRepository;
    private final FacturaRepository facturaRepository;
    private final ArticuloRepository articuloRepository;
    private final DetalleFacturaMapper detalleFacturaMapper;

    public DetalleFacturaServiceImpl(DetalleFacturaRepository detalleFacturaRepository,
                                     FacturaRepository facturaRepository,
                                     ArticuloRepository articuloRepository,
                                     DetalleFacturaMapper detalleFacturaMapper) {
        this.detalleFacturaRepository = detalleFacturaRepository;
        this.facturaRepository = facturaRepository;
        this.articuloRepository = articuloRepository;
        this.detalleFacturaMapper = detalleFacturaMapper;
    }

    @Override
    public DetalleFacturaDto createDetalleFactura(DetalleFacturaDto detalleFacturaDto) {

        // validacion para las relaciones
        Factura factura = facturaRepository.findById(detalleFacturaDto.factura_folio())
            .orElseThrow(() -> new ResourceNotFoundException("Factura no encontrada con folio: " + detalleFacturaDto.factura_folio()));

        Articulo articulo = articuloRepository.findById(detalleFacturaDto.articulo_codigo())
            .orElseThrow(() -> new ResourceNotFoundException("Articulo no encontrado con codigo: " + detalleFacturaDto.articulo_codigo()));

        DetalleFactura detalleFactura = detalleFacturaMapper.toEntity(detalleFacturaDto);

        // Asignar relaciones
        detalleFactura.setFactura(factura);
        detalleFactura.setArticulo(articulo);

        DetalleFactura savedDetalleFactura = detalleFacturaRepository.save(detalleFactura);

        return detalleFacturaMapper.toDto(savedDetalleFactura);
    }

    @Override
    public DetalleFacturaDto getDetalleFacturaById(Integer id) {
        DetalleFactura detalleFactura = detalleFacturaRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("DetalleFactura no encontrado con id: " + id));

        return detalleFacturaMapper.toDto(detalleFactura);
    }

    @Override
    public List<DetalleFacturaDto> getAllDetalleFacturas() {
        List<DetalleFactura> detalleFacturas = detalleFacturaRepository.findAll();
        return detalleFacturas.stream().map(detalleFacturaMapper::toDto).toList();
    }

    @Override
    public DetalleFacturaDto updateDetalleFactura(Integer id, DetalleFacturaDto detalleFacturaDto) {
        DetalleFactura detalleFactura = detalleFacturaRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("DetalleFactura no encontrado con id: " + id));

        detalleFactura.setCantidad(detalleFacturaDto.cantidad());
        detalleFactura.setPrecio_unitario(detalleFacturaDto.precio_unitario());

        // actualizar relaciones si son diferentes
        if (!detalleFactura.getFactura().getFolio().equals(detalleFacturaDto.factura_folio())) {
            Factura factura = facturaRepository.findById(detalleFacturaDto.factura_folio())
                .orElseThrow(() -> new ResourceNotFoundException("Factura no encontrada con folio: " + detalleFacturaDto.factura_folio()));
            detalleFactura.setFactura(factura);
        }

        if (!detalleFactura.getArticulo().getCodigo().equals(detalleFacturaDto.articulo_codigo())) {
            Articulo articulo = articuloRepository.findById(detalleFacturaDto.articulo_codigo())
                .orElseThrow(() -> new ResourceNotFoundException("Articulo no encontrado con codigo: " + detalleFacturaDto.articulo_codigo()));
            detalleFactura.setArticulo(articulo);
        }

        DetalleFactura updatedDetalleFactura = detalleFacturaRepository.save(detalleFactura);

        return detalleFacturaMapper.toDto(updatedDetalleFactura);
    }

    @Override
    public DetalleFacturaDto deleteDetalleFactura(Integer id) {
        detalleFacturaRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("DetalleFactura no encontrado con id: " + id));

        detalleFacturaRepository.deleteById(id);
        return null;
    }
}


