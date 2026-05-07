package com.orlando.apirest.service;

import com.orlando.apirest.dto.FacturaDto;

import java.util.List;

public interface FacturaService {
    FacturaDto createFactura(FacturaDto facturaDto);

    FacturaDto getFacturaById(String folio);

    List<FacturaDto> getAllFacturas();

    FacturaDto updateFactura(String folio, FacturaDto facturaDto);

    FacturaDto deleteFactura(String folio);
}

