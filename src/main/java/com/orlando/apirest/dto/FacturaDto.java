package com.orlando.apirest.dto;

import java.time.LocalDate;

public record FacturaDto(String folio, LocalDate fecha, String cliente_codigo, String vendedor_codigo, String iva_codigo) {
}
