package com.orlando.apirest.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.util.List;

@Data
@Entity
@Table(name = "articulos")
public class Articulo {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String codigo;
    private String descripcion;
    private BigDecimal precio_unitario;

    @OneToMany(mappedBy = "articulo")
    @JsonIgnore
    private List<DetalleFactura> detalles;

    public Articulo(String codigo, String descripcion, BigDecimal precio_unitario) {
        this.codigo = codigo;
        this.descripcion = descripcion;
        this.precio_unitario = precio_unitario;
    }
}
