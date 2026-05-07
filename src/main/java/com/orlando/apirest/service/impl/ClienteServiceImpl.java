package com.orlando.apirest.service.impl;

import com.orlando.apirest.dto.ClienteDto;
import com.orlando.apirest.entity.Cliente;
import com.orlando.apirest.exception.ResourceNotFoundException;
import com.orlando.apirest.mapper.ClienteMapper;
import com.orlando.apirest.repository.ClienteRepository;
import com.orlando.apirest.service.ClienteService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ClienteServiceImpl implements ClienteService {

    private final ClienteRepository clienteRepository;
    private final ClienteMapper clienteMapper;

    public ClienteServiceImpl(ClienteRepository clienteRepository, ClienteMapper clienteMapper){
        this.clienteRepository = clienteRepository;
        this.clienteMapper = clienteMapper;
    }

    @Override
    public ClienteDto createCliente(ClienteDto clienteDto) {
        Cliente cliente = clienteMapper.toEntity(clienteDto);
        Cliente savedCliente = clienteRepository.save(cliente);

        return clienteMapper.toDto(savedCliente);
    }

    @Override
    public ClienteDto getClienteById(String codigo) {
        Cliente cliente = clienteRepository.findById(codigo).orElseThrow(()-> new ResourceNotFoundException("Cliente no encontrado con codigo:"+ codigo));

        return clienteMapper.toDto(cliente);
    }

    @Override
    public List<ClienteDto> getAllClientes() {
        List<Cliente> clientes = clienteRepository.findAll();
        return clientes.stream().map(clienteMapper::toDto).toList();
    }

    @Override
    public ClienteDto updateCliente(String codigo, ClienteDto clienteDto) {
        Cliente cliente = clienteRepository.findById(codigo).orElseThrow(()-> new  ResourceNotFoundException("Cliente no encontrado con codigo:"+ codigo));

        cliente.setNombre(clienteDto.nombre());

        Cliente updatedCliente = clienteRepository.save(cliente);

        return clienteMapper.toDto(updatedCliente);
    }

    @Override
    public ClienteDto deleteCliente(String codigo) {
        Cliente cliente = clienteRepository.findById(codigo).orElseThrow(()-> new  ResourceNotFoundException("Cliente no encontrado con codigo:"+ codigo));

        clienteRepository.deleteById(codigo);
        return null;
    }
}
