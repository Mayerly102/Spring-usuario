package com.proyecto.api.Service;

import java.util.List;
import java.util.Optional;

import com.proyecto.api.Entity.Cliente;

public interface ClienteService {
	
	List<Cliente> lstCliente();
	
	Optional<Cliente> buscarCliente(Integer idCliente); 
	
	Cliente guardarCliente(Cliente cliente);
	
	void eliminarCliente(Integer idCliente);
}
