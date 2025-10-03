package com.filmer.BlogPeliculasJC.dao;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.filmer.BlogPeliculasJC.entities.Rol;
import com.filmer.BlogPeliculasJC.enums.RolNombre;

@Repository
public interface IRolDAO extends JpaRepository<Rol, Integer>{

	
		Optional<Rol> findByRolNombre(RolNombre rolNombre);
	boolean existsByRolNombre(RolNombre rolnNombre);
	
	
}
