package com.miAppJava;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.miAppJava.daoFactory.DaoFactory;
import com.miAppJava.models.Cliente;
import com.miAppJava.models.ObraSocial;

@SpringBootApplication
public class Clase12SegundaEntrega1Application implements CommandLineRunner{

	@Autowired	
	private DaoFactory dao;
	
	public static void main(String[] args) {
		SpringApplication.run(Clase12SegundaEntrega1Application.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
	    try {

	      
	    	 ObraSocial obraSocial1 = new ObraSocial("IOMA");
	        ObraSocial obraSocial2 = new ObraSocial("OSECAC");
	        ObraSocial obraSocial3 = new ObraSocial("OSDE");
	        ObraSocial obraSocial4 = new ObraSocial("OSPE");
	        ObraSocial obraSocial5 = new ObraSocial("SWISS MEDICAL");

	   
	        dao.persistirObraSocial(obraSocial1);
	        dao.persistirObraSocial(obraSocial2);
	        dao.persistirObraSocial(obraSocial3);
	        dao.persistirObraSocial(obraSocial4);
	        dao.persistirObraSocial(obraSocial5);


	        Cliente cliente1 = new Cliente("Lautaro", "Braile", 99999999, "L99999999", 26);
	        Cliente cliente2 = new Cliente("Alberto", "Ortega", 88888888, "L88888888", 43);
	        Cliente cliente3 = new Cliente("Carlos", "Martz", 77777777, "L77777777", 32);
	        Cliente cliente4 = new Cliente("Hector", "Lavoe", 66666666, "L66666666", 50);
	        Cliente cliente5 = new Cliente("Celia", "Cruz", 55555555, "L55555555", 40);

	  
	        dao.persistirCliente(cliente1);
	        dao.persistirCliente(cliente2);
	        dao.persistirCliente(cliente3);
	        dao.persistirCliente(cliente4);
	        dao.persistirCliente(cliente5);


	        dao.asignarObraSocialACliente(cliente1.getId(), List.of(obraSocial1.getId()));
	        dao.asignarObraSocialACliente(cliente2.getId(), List.of(obraSocial2.getId()));
	        dao.asignarObraSocialACliente(cliente3.getId(), List.of(obraSocial3.getId()));
	        dao.asignarObraSocialACliente(cliente4.getId(), List.of(obraSocial4.getId()));
	        dao.asignarObraSocialACliente(cliente5.getId(), List.of(obraSocial5.getId()));

	    }catch(Exception err){
	        System.out.println(err.getMessage());
	    }
	}



	
	
}

