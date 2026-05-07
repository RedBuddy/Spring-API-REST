package com.orlando.apirest.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Data;

import java.util.List;

@Data
@Entity
@Table(name = "vendedores")
public class Vendedor {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String codigo;
    private String nombre;

    @OneToMany(mappedBy = "vendedor")
    @JsonIgnore
    private List<Factura> facturas;

    public Vendedor() {
    }

    public Vendedor(String codigo, String nombre) {
        this.codigo = codigo;
        this.nombre = nombre;
    }
}
