package com.orlando.apirest.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Data;

import java.math.BigDecimal;

@Data
@Entity
@Table(name = "detalle_facturas")
public class DetalleFactura {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne
    @JoinColumn(name = "factura_folio", referencedColumnName = "folio")
    @JsonIgnore
    private Factura factura;

    @ManyToOne
    @JoinColumn(name = "articulo_codigo", referencedColumnName = "codigo")
    private Articulo articulo;

    private Integer cantidad;
    private BigDecimal precio_unitario;
}


