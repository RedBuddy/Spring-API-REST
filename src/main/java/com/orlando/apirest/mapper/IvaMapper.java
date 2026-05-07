package com.orlando.apirest.mapper;

import com.orlando.apirest.dto.IvaDto;
import com.orlando.apirest.entity.Iva;
import org.springframework.stereotype.Component;

@Component
public class IvaMapper {

    public IvaDto toDto(Iva iva){
        return new IvaDto(iva.getCodigo(), iva.getDescripcion(), iva.getPorcentaje());
    }

    public Iva toEntity(IvaDto ivaDto){
        return new Iva(ivaDto.codigo(), ivaDto.descripcion(), ivaDto.porcentaje());
    }

}
