package com.proyecto.api.Repository;

import org.springframework.data.jpa.repository.support.JpaRepositoryImplementation;

import com.proyecto.api.Entity.Cliente;

public interface ClienteRepository extends JpaRepositoryImplementation<Cliente, Integer> {

}
