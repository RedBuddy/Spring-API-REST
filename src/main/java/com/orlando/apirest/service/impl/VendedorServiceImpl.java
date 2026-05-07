package com.orlando.apirest.service.impl;

import com.orlando.apirest.dto.VendedorDto;
import com.orlando.apirest.entity.Vendedor;
import com.orlando.apirest.exception.ResourceNotFoundException;
import com.orlando.apirest.mapper.VendedorMapper;
import com.orlando.apirest.repository.VendedorRepository;
import com.orlando.apirest.service.VendedorService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class VendedorServiceImpl implements VendedorService {
    private final VendedorRepository vendedorRepository;
    private final VendedorMapper vendedorMapper;

    public VendedorServiceImpl(VendedorRepository vendedorRepository, VendedorMapper vendedorMapper){
        this.vendedorRepository = vendedorRepository;
        this.vendedorMapper = vendedorMapper;
    }

    @Override
    public VendedorDto createVendedor(VendedorDto vendedorDto) {
        Vendedor vendedor = vendedorMapper.toEntity(vendedorDto);
        Vendedor savedVendedor = vendedorRepository.save(vendedor);

        return vendedorMapper.toDto(savedVendedor);
    }

    @Override
    public VendedorDto getVendedorById(String codigo) {
        Vendedor vendedor = vendedorRepository.findById(codigo).orElseThrow(()-> new ResourceNotFoundException("Vendedor no encontrado con codigo:"+ codigo));

        return vendedorMapper.toDto(vendedor);
    }

    @Override
    public List<VendedorDto> getAllVendedores() {
        List<Vendedor> vendedores = vendedorRepository.findAll();
        return vendedores.stream().map(vendedorMapper::toDto).toList();
    }

    @Override
    public VendedorDto updateVendedor(String codigo, VendedorDto vendedorDto) {
        Vendedor vendedor = vendedorRepository.findById(codigo).orElseThrow(()-> new  ResourceNotFoundException("Vendedor no encontrado con codigo:"+ codigo));

        vendedor.setNombre(vendedorDto.nombre());

        Vendedor updatedVendedor = vendedorRepository.save(vendedor);

        return vendedorMapper.toDto(updatedVendedor);
    }

    @Override
    public VendedorDto deleteVendedor(String codigo) {
        Vendedor vendedor = vendedorRepository.findById(codigo).orElseThrow(()-> new  ResourceNotFoundException("Vendedor no encontrado con codigo:"+ codigo));

        vendedorRepository.deleteById(codigo);
        return null;
    }
}
