package com.proyecto.api.Controller;

import java.util.List;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.proyecto.api.Entity.Cliente;
import com.proyecto.api.Service.ClienteService;

@RestController
@RequestMapping("/api/clientes")
public class clienteController {

	
	@Autowired
	private ClienteService clienteService;

   
	
	@GetMapping
	public List<Cliente> lstClienteList(){
		return clienteService.lstCliente();
	}
	
	
	
	@PostMapping
	public ResponseEntity<Cliente> crearCliente(@RequestBody Cliente nuevoCliente) {
	    Cliente clienteGuardado = clienteService.guardarCliente(nuevoCliente);
	    return ResponseEntity.ok(clienteGuardado);
		
	}
	
	@PutMapping("/{idCliente}")
	public ResponseEntity<Cliente> actualizarCliente(
			@PathVariable Integer idCliente, 
			@RequestBody Cliente clienteActualizado ) {
				Optional<Cliente> clienteExistente = clienteService.buscarCliente(idCliente);
				
				if (clienteExistente.isPresent()) {
					
					Cliente cliente = clienteExistente.get();
					
					
					
					cliente.setNombreCliente(clienteActualizado.getNombreCliente());
					cliente.setApellidoCliente(clienteActualizado.getApellidoCliente());
					cliente.setCorreoCliente(clienteActualizado.getCorreoCliente());
					cliente.setCelularCliente(clienteActualizado.getCelularCliente());
					
					Cliente clienteGuardado = clienteService.guardarCliente(cliente);
					
					return ResponseEntity.ok(clienteGuardado);
				}else {
					return ResponseEntity.notFound().build();
					}
						
	}
	
	@DeleteMapping("/{idCliente}")
	public ResponseEntity<Void> eliminarCliente(@PathVariable Integer idCliente){
		Optional<Cliente> clienteExistente = clienteService.buscarCliente(idCliente);
		if (clienteExistente.isPresent()) {
			clienteService.eliminarCliente(idCliente);
			return ResponseEntity.noContent().build();
		}else {
			return ResponseEntity.notFound().build();
		}
		
	}
}
