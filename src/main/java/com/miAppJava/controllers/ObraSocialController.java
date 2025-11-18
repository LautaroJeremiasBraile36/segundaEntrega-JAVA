package com.miAppJava.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


import com.miAppJava.models.ObraSocial;



import com.miAppJava.services.ObraSocialService;

@RestController
@RequestMapping("/api/obrasSociales")
public class ObraSocialController {

	@Autowired
	private ObraSocialService obraSocialService;
	
	@GetMapping
	public ResponseEntity<List<ObraSocial>> getAllObrasSociales(){
		try {
			List<ObraSocial> obrasSociales = obraSocialService.findAll();
			return ResponseEntity.ok(obrasSociales);
		}catch(Exception e) {
			return ResponseEntity.internalServerError().build();
		}
	};
	
	@GetMapping("/{obraSocialId}")
	public ResponseEntity<ObraSocial> obraSocialService(@PathVariable Long obraSocialId) {
		try {
			ObraSocial obraSocial = obraSocialService.findById(obraSocialId);
			return ResponseEntity.ok(obraSocial);
		}catch(IllegalArgumentException e) {
			return ResponseEntity.notFound().build();
		}catch(Exception e) {
			return ResponseEntity.internalServerError().build();
		}
	}
	@PostMapping("/create")
	public ResponseEntity<ObraSocial> createObraSocial(@RequestBody ObraSocial obraSocial) {
		try {
			ObraSocial obraSocialCreada = obraSocialService.save(obraSocial);
			return ResponseEntity.status(HttpStatus.CREATED).body(obraSocialCreada);
		}catch(Exception e) {
			return ResponseEntity.internalServerError().build();
		}
		
	}
	
	@PutMapping("/{obraSocialId}")
	public ResponseEntity<ObraSocial> updateObraSocialById(
			@PathVariable Long obraSocialId, @RequestBody ObraSocial obraSocialActualizada){
		try {
			ObraSocial obraSocial = obraSocialService.update(obraSocialId, obraSocialActualizada);
			return ResponseEntity.ok(obraSocial);
		}catch(IllegalArgumentException e) {
			return ResponseEntity.notFound().build();
		}catch(Exception e) {
			return ResponseEntity.internalServerError().build();
		}
		
		
	}
	
	@DeleteMapping("/{obraSocialId}")
	public ResponseEntity<Void> deleteObraSocialById(@PathVariable Long obraSocialId) {
		try {
			obraSocialService.deleteById(obraSocialId);
			return ResponseEntity.noContent().build();
		}catch(IllegalArgumentException e) {
			return ResponseEntity.notFound().build();
		}catch(Exception e) {
			return ResponseEntity.internalServerError().build();
		}
	}
	
	
}
