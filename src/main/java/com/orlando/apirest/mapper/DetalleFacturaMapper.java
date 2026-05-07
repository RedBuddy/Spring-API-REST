package com.orlando.apirest.mapper;

import com.orlando.apirest.dto.DetalleFacturaDto;
import com.orlando.apirest.entity.DetalleFactura;
import org.springframework.stereotype.Component;

@Component
public class DetalleFacturaMapper {

    public DetalleFacturaDto toDto(DetalleFactura detalleFactura){
        return new DetalleFacturaDto(
            detalleFactura.getId(),
            detalleFactura.getFactura().getFolio(),
            detalleFactura.getArticulo().getCodigo(),
            detalleFactura.getCantidad(),
            detalleFactura.getPrecio_unitario()
        );
    }

    public DetalleFactura toEntity(DetalleFacturaDto detalleFacturaDto){
        DetalleFactura detalleFactura = new DetalleFactura();
        detalleFactura.setId(detalleFacturaDto.id());
        detalleFactura.setCantidad(detalleFacturaDto.cantidad());
        detalleFactura.setPrecio_unitario(detalleFacturaDto.precio_unitario());
        return detalleFactura;
    }
}

