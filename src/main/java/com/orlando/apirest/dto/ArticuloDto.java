package com.orlando.apirest.dto;

import java.math.BigDecimal;

public record ArticuloDto(String codigo, String descripcion, BigDecimal precio_unitario) {
}
