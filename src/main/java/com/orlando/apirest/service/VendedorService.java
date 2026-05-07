package com.orlando.apirest.service;

import com.orlando.apirest.dto.VendedorDto;

import java.util.List;

public interface VendedorService {
    VendedorDto createVendedor(VendedorDto vendedorDto);

    VendedorDto getVendedorById(String codigo);

    List<VendedorDto> getAllVendedores();

    VendedorDto updateVendedor(String codigo, VendedorDto vendedorDto);

    VendedorDto deleteVendedor(String codigo);
}
