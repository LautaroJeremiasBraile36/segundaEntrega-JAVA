package com.miAppJava.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.miAppJava.interfaces.CRUDInterface;
import com.miAppJava.models.Cliente;
import com.miAppJava.repositories.ClienteRepository;


@Service
public class ClienteService implements CRUDInterface<Cliente, Long> {
	
	
    @Autowired
	private ClienteRepository repo;
	
	
	@Override
	public List<Cliente> findAll() {
	
		return repo.findAll();
	}

	@Override
	public Cliente findById(Long id) {
	
		return repo.findById(id)
				.orElseThrow(()-> new IllegalArgumentException("Cliente no encontrado!"));
				
	}

	@Override
	public Cliente save(Cliente nuevoCliente) {
		
		return repo.save(nuevoCliente);
	}

	@Override
	@Transactional
	public Cliente update(Long id, Cliente clienteActualizado) {
		
		Cliente cliente = findById(id);
		
		if(clienteActualizado.getNombre() != null && !clienteActualizado.getNombre().isEmpty()) {
			cliente.setNombre(clienteActualizado.getNombre());
		}
		
		if(clienteActualizado.getApellido() !=null && !clienteActualizado.getApellido().isEmpty()) {
			cliente.setApellido(clienteActualizado.getApellido());
		}
		if(clienteActualizado.getDni() !=0) {
			cliente.setDni(clienteActualizado.getDni());
		}
		if(clienteActualizado.getEdad() !=0) {
			cliente.setEdad(clienteActualizado.getEdad());
		}
		if(clienteActualizado.getLegajo() !=null && !clienteActualizado.getLegajo().isEmpty()) {
			cliente.setLegajo(clienteActualizado.getLegajo());
		}
		return repo.save(cliente);
		}

	@Override
	public void deleteById(Long id) {
	
		if(!repo.existsById(id)) {
			throw new IllegalArgumentException("Cliente no encontrado!");
		}
		repo.deleteById(id);
		
	}

}
