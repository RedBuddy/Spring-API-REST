package com.orlando.apirest.service;

import com.orlando.apirest.dto.IvaDto;

import java.util.List;

public interface IvaService {
    IvaDto createIva(IvaDto ivaDto);

    IvaDto getIvaById(String codigo);

    List<IvaDto> getAllIvas();

    IvaDto updateIva(String codigo, IvaDto ivaDto);

    IvaDto deleteIva(String codigo);
}
