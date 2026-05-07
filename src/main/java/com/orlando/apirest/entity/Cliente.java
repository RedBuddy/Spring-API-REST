package com.orlando.apirest.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Data;

import java.util.List;

@Data
@Entity
@Table(name = "clientes")
public class Cliente {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String codigo;
    private String nombre;

    @OneToMany(mappedBy = "cliente")
    @JsonIgnore
    private List<Factura> facturas;

    public Cliente() {
    }

    public Cliente(String codigo, String nombre) {
        this.codigo = codigo;
        this.nombre = nombre;
    }
}
