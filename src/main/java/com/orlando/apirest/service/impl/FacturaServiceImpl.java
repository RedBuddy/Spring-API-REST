package com.orlando.apirest.service.impl;

import com.orlando.apirest.dto.FacturaDto;
import com.orlando.apirest.entity.Factura;
import com.orlando.apirest.entity.Cliente;
import com.orlando.apirest.entity.Vendedor;
import com.orlando.apirest.entity.Iva;
import com.orlando.apirest.exception.ResourceNotFoundException;
import com.orlando.apirest.mapper.FacturaMapper;
import com.orlando.apirest.repository.FacturaRepository;
import com.orlando.apirest.repository.ClienteRepository;
import com.orlando.apirest.repository.VendedorRepository;
import com.orlando.apirest.repository.IvaRepository;
import com.orlando.apirest.service.FacturaService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FacturaServiceImpl implements FacturaService {
    private final FacturaRepository facturaRepository;
    private final ClienteRepository clienteRepository;
    private final VendedorRepository vendedorRepository;
    private final IvaRepository ivaRepository;
    private final FacturaMapper facturaMapper;

    public FacturaServiceImpl(FacturaRepository facturaRepository,
                              ClienteRepository clienteRepository,
                              VendedorRepository vendedorRepository,
                              IvaRepository ivaRepository,
                              FacturaMapper facturaMapper) {
        this.facturaRepository = facturaRepository;
        this.clienteRepository = clienteRepository;
        this.vendedorRepository = vendedorRepository;
        this.ivaRepository = ivaRepository;
        this.facturaMapper = facturaMapper;
    }

    @Override
    public FacturaDto createFactura(FacturaDto facturaDto) {
        // validacion para las relaciones
        Cliente cliente = clienteRepository.findById(facturaDto.cliente_codigo())
                .orElseThrow(() -> new ResourceNotFoundException("Cliente no encontrado con codigo: " + facturaDto.cliente_codigo()));

        Vendedor vendedor = vendedorRepository.findById(facturaDto.vendedor_codigo())
                .orElseThrow(() -> new ResourceNotFoundException("Vendedor no encontrado con codigo: " + facturaDto.vendedor_codigo()));

        Iva iva = ivaRepository.findById(facturaDto.iva_codigo())
                .orElseThrow(() -> new ResourceNotFoundException("IVA no encontrado con codigo: " + facturaDto.iva_codigo()));

        Factura factura = facturaMapper.toEntity(facturaDto);

        // Asignar relaciones
        factura.setCliente(cliente);
        factura.setVendedor(vendedor);
        factura.setIva(iva);

        Factura savedFactura = facturaRepository.save(factura);

        return facturaMapper.toDto(savedFactura);
    }

    @Override
    public FacturaDto getFacturaById(String folio) {
        Factura factura = facturaRepository.findById(folio)
                .orElseThrow(() -> new ResourceNotFoundException("Factura no encontrada con folio: " + folio));

        return facturaMapper.toDto(factura);
    }

    @Override
    public List<FacturaDto> getAllFacturas() {
        List<Factura> facturas = facturaRepository.findAll();
        return facturas.stream().map(facturaMapper::toDto).toList();
    }

    @Override
    public FacturaDto updateFactura(String folio, FacturaDto facturaDto) {
        Factura factura = facturaRepository.findById(folio)
                .orElseThrow(() -> new ResourceNotFoundException("Factura no encontrada con folio: " + folio));

        factura.setFecha(facturaDto.fecha());

        // actualizar relaciones si son diferentes
        if (!factura.getCliente().getCodigo().equals(facturaDto.cliente_codigo())) {
            Cliente cliente = clienteRepository.findById(facturaDto.cliente_codigo())
                    .orElseThrow(() -> new ResourceNotFoundException("Cliente no encontrado con codigo: " + facturaDto.cliente_codigo()));
            factura.setCliente(cliente);
        }

        if (!factura.getVendedor().getCodigo().equals(facturaDto.vendedor_codigo())) {
            Vendedor vendedor = vendedorRepository.findById(facturaDto.vendedor_codigo())
                    .orElseThrow(() -> new ResourceNotFoundException("Vendedor no encontrado con codigo: " + facturaDto.vendedor_codigo()));
            factura.setVendedor(vendedor);
        }

        if (!factura.getIva().getCodigo().equals(facturaDto.iva_codigo())) {
            Iva iva = ivaRepository.findById(facturaDto.iva_codigo())
                    .orElseThrow(() -> new ResourceNotFoundException("IVA no encontrado con codigo: " + facturaDto.iva_codigo()));
            factura.setIva(iva);
        }

        Factura updatedFactura = facturaRepository.save(factura);

        return facturaMapper.toDto(updatedFactura);
    }

    @Override
    public FacturaDto deleteFactura(String folio) {
        Factura factura = facturaRepository.findById(folio)
                .orElseThrow(() -> new ResourceNotFoundException("Factura no encontrada con folio: " + folio));

        facturaRepository.deleteById(folio);
        return null;
    }
}

