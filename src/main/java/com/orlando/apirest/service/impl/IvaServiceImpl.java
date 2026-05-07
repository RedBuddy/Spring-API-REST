package com.orlando.apirest.service.impl;

import com.orlando.apirest.dto.IvaDto;
import com.orlando.apirest.entity.Iva;
import com.orlando.apirest.exception.ResourceNotFoundException;
import com.orlando.apirest.mapper.IvaMapper;
import com.orlando.apirest.repository.IvaRepository;
import com.orlando.apirest.service.IvaService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class IvaServiceImpl implements IvaService {
    private final IvaRepository ivaRepository;
    private final IvaMapper ivaMapper;

    public IvaServiceImpl(IvaRepository ivaRepository, IvaMapper ivaMapper){
        this.ivaRepository = ivaRepository;
        this.ivaMapper = ivaMapper;
    }

    @Override
    public IvaDto createIva(IvaDto ivaDto) {
        Iva iva = ivaMapper.toEntity(ivaDto);
        Iva savedIva = ivaRepository.save(iva);

        return ivaMapper.toDto(savedIva);
    }

    @Override
    public IvaDto getIvaById(String codigo) {
        Iva iva = ivaRepository.findById(codigo).orElseThrow(()-> new ResourceNotFoundException("Iva no encontrado con codigo:"+ codigo));

        return ivaMapper.toDto(iva);
    }

    @Override
    public List<IvaDto> getAllIvas() {
        List<Iva> ivas = ivaRepository.findAll();
        return ivas.stream().map(ivaMapper::toDto).toList();
    }

    @Override
    public IvaDto updateIva(String codigo, IvaDto ivaDto) {
        Iva iva = ivaRepository.findById(codigo).orElseThrow(()-> new  ResourceNotFoundException("Iva no encontrado con codigo:"+ codigo));

        iva.setDescripcion(ivaDto.descripcion());
        iva.setPorcentaje(ivaDto.porcentaje());

        Iva updatedIva = ivaRepository.save(iva);

        return ivaMapper.toDto(updatedIva);
    }

    @Override
    public IvaDto deleteIva(String codigo) {
        Iva iva = ivaRepository.findById(codigo).orElseThrow(()-> new  ResourceNotFoundException("Iva no encontrado con codigo:"+ codigo));

        ivaRepository.deleteById(codigo);
        return null;
    }
}


