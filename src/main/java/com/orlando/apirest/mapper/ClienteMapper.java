package com.orlando.apirest.mapper;

import com.orlando.apirest.dto.ClienteDto;
import com.orlando.apirest.entity.Cliente;
import org.springframework.stereotype.Component;

@Component
public class ClienteMapper {

    public ClienteDto toDto(Cliente cliente){
       return new ClienteDto(cliente.getCodigo(), cliente.getNombre());
    }

    public Cliente toEntity(ClienteDto clienteDto){
        return new Cliente(clienteDto.codigo(), clienteDto.nombre());
    }
}
