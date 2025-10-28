package com.proyecto.api.Service;

import java.util.List;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.proyecto.api.Entity.Cliente;
import com.proyecto.api.Repository.ClienteRepository;

@Service
public class ClienteServiceImpl implements ClienteService {

	@Autowired
	private ClienteRepository clienteRepository;
	
	@Override
	public List<Cliente> lstCliente() {
		return clienteRepository.findAll(); 
	}

	@Override
	public Optional<Cliente> buscarCliente(Integer idCliente) {
		
		return clienteRepository.findById(idCliente);
	}

	@Override
	public Cliente guardarCliente(Cliente cliente) {
		
		 return clienteRepository.save(cliente);
	}

	@Override
	public void eliminarCliente(Integer idCliente) {
		clienteRepository.deleteById(idCliente);
	}

}
