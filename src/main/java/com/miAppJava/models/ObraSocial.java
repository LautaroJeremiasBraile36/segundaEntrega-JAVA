package com.miAppJava.models;




import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;


@Entity
@Table(name = "ObraSocial")


public class ObraSocial {

	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@Column(name = "Nombre", nullable = false)
	private String nombre;
	
	@ManyToMany(fetch = FetchType.EAGER)
	@JoinTable(
			
			name = "ObraSocial_Cliente",
			joinColumns = @JoinColumn(name = "ObraSocial_id"),
			inverseJoinColumns = @JoinColumn(name = "Cliente_id")
			
			)
	@JsonIgnore
	private List<Cliente> clientes = new ArrayList<>();

	public ObraSocial() {
		super();
		// TODO Auto-generated constructor stub
	}

	public ObraSocial(String nombre) {
		super();
	
		this.nombre = nombre;
	}
	
	
	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public List<Cliente> getClientes() {
		return clientes;
	}

	public void setClientes(List<Cliente> clientes) {
		this.clientes = clientes;
	}



	@Override
	public String toString() {
		return "ObraSocial [id=" + id + ", nombre=" + "]";
	
	
	
	
	
	
	
		
	}
}
	
	
	


