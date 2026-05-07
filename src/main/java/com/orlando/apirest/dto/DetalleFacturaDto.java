package com.orlando.apirest.dto;

import java.math.BigDecimal;

public record DetalleFacturaDto(Integer id, String factura_folio, String articulo_codigo, Integer cantidad, BigDecimal precio_unitario) {
}
