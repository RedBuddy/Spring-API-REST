package com.orlando.apirest.mapper;

import com.orlando.apirest.dto.FacturaDto;
import com.orlando.apirest.entity.Factura;
import org.springframework.stereotype.Component;

@Component
public class FacturaMapper {

    public FacturaDto toDto(Factura factura){
        return new FacturaDto(factura.getFolio(), factura.getFecha(), factura.getCliente().getCodigo(), factura.getVendedor().getCodigo(), factura.getIva().getCodigo());
    }

    public Factura toEntity(FacturaDto facturaDto){
        Factura factura = new Factura();
        factura.setFolio(facturaDto.folio());
        factura.setFecha(facturaDto.fecha());
        return factura;
    }
}

