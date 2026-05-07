package com.orlando.apirest.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

@Data
@Entity
@Table(name = "ivas")
public class Iva {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String codigo;
    private String descripcion;
    private BigDecimal porcentaje;

    @OneToMany(mappedBy = "iva")
    @JsonIgnore
    private List<Factura> facturas;

    public Iva() {
    }

    public Iva(String codigo, String descripcion, BigDecimal porcentaje) {
        this.codigo = codigo;
        this.descripcion = descripcion;
        this.porcentaje = porcentaje;
    }

}
