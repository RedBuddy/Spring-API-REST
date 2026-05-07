package com.orlando.apirest.dto;

import java.math.BigDecimal;

public record IvaDto(String codigo, String descripcion, BigDecimal porcentaje) {
}
