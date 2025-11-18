package com.miAppJava.daoFactory;

import java.util.List;

import org.springframework.stereotype.Service;

import com.miAppJava.models.Cliente;
import com.miAppJava.models.ObraSocial;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;
import jakarta.transaction.Transactional;

@Service

public class DaoFactory {
	@PersistenceContext
	private EntityManager em;
	
	
	@Transactional
	public void persistirCliente(Cliente cliente) {
		em.persist(cliente);}
	@Transactional
	public void persistirObraSocial (ObraSocial obraSocial) {
		em.persist(obraSocial);}
	
	@Transactional
	public ObraSocial getObraSocialById(Long obraSocialId) throws Exception {
		try {
			TypedQuery<ObraSocial> query = em.createQuery("SELECT oS FROM ObraSocial oS WHERE oS.id = :id", ObraSocial.class);
			return query.setParameter("id", obraSocialId).getSingleResult();
		} catch(Exception Err) {
			throw new Exception("La obra social no existe!");
		}
	}
	@Transactional
	public Cliente getClienteById(Long clienteId) throws Exception {
		try {
			TypedQuery<Cliente> query = em.createQuery("SELECT c FROM Cliente c WHERE c.id = :id", Cliente.class);
			return query.setParameter("id", clienteId).getSingleResult();
		} catch(Exception Err) {
			throw new Exception("El cliente no existe!");
		}
	}
	
	@Transactional
	public void asignarObraSocialACliente(Long clienteId, List<Long> obrasSocialesId) throws Exception {

	    Cliente cliente = getClienteById(clienteId);

	    for(Long obraId : obrasSocialesId){

	        ObraSocial obra = getObraSocialById(obraId);

	        cliente.getObrasSociales().add(obra);
	        obra.getClientes().add(cliente);

	        em.merge(obra);
	    }

	    em.merge(cliente);
	    em.flush();
	}

}
