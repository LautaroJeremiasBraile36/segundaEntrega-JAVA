package com.miAppJava.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.miAppJava.models.Cliente;

public interface ClienteRepository extends JpaRepository<Cliente, Long> {

}
