package com.orlando.apirest.service;

import com.orlando.apirest.dto.DetalleFacturaDto;

import java.util.List;

public interface DetalleFacturaService {
    DetalleFacturaDto createDetalleFactura(DetalleFacturaDto detalleFacturaDto);

    DetalleFacturaDto getDetalleFacturaById(Integer id);

    List<DetalleFacturaDto> getAllDetalleFacturas();

    DetalleFacturaDto updateDetalleFactura(Integer id, DetalleFacturaDto detalleFacturaDto);

    DetalleFacturaDto deleteDetalleFactura(Integer id);
}

