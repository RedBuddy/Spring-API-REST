package com.orlando.apirest.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDate;
import java.util.List;

@Data
@Entity
@Table(name = "facturas")
public class Factura {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String folio;
    private LocalDate fecha;

    @ManyToOne
    @JoinColumn(name = "cliente_codigo", referencedColumnName = "codigo")
    private Cliente cliente;

    @ManyToOne
    @JoinColumn(name = "vendedor_codigo", referencedColumnName = "codigo")
    private Vendedor vendedor;

    @ManyToOne
    @JoinColumn(name = "iva_codigo", referencedColumnName = "codigo")
    private Iva iva;

    @OneToMany(mappedBy = "factura")
    @JsonIgnore
    private List<DetalleFactura> detalles;

}


