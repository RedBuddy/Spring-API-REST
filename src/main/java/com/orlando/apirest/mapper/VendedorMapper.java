package com.orlando.apirest.mapper;

import com.orlando.apirest.dto.VendedorDto;
import com.orlando.apirest.entity.Vendedor;
import org.springframework.stereotype.Component;

@Component
public class VendedorMapper {

    public VendedorDto toDto(Vendedor vendedor){
        return new VendedorDto(vendedor.getCodigo(), vendedor.getNombre());
    }

    public Vendedor toEntity(VendedorDto vendedorDto){
        return new Vendedor(vendedorDto.codigo(), vendedorDto.nombre());
    }
}
