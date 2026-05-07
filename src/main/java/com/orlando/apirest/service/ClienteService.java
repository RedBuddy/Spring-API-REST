package com.orlando.apirest.service;

import com.orlando.apirest.dto.ClienteDto;

import java.util.List;

public interface ClienteService {

    ClienteDto createCliente(ClienteDto clienteDto);

    ClienteDto getClienteById(String codigo);

    List<ClienteDto> getAllClientes();

    ClienteDto updateCliente(String codigo, ClienteDto clienteDto);

    ClienteDto deleteCliente(String codigo);
}
