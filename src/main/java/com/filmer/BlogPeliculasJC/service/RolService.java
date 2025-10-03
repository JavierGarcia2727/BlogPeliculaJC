package com.filmer.BlogPeliculasJC.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.filmer.BlogPeliculasJC.dao.IRolDAO;
import com.filmer.BlogPeliculasJC.entities.Rol;
import com.filmer.BlogPeliculasJC.enums.RolNombre;

@Service
public class RolService {

	@Autowired
	private IRolDAO rolDAo;
	
	public void guardarRol(Rol rol) {
		
		rolDAo.save(rol);
		
	}
	
	
	public Optional<Rol> getByRolNombre(RolNombre rolNombre){
		
		return rolDAo.findByRolNombre(rolNombre);
	}
	
	
	public boolean existsByRolNombre(RolNombre rolNombre){
		
		return rolDAo.existsByRolNombre(rolNombre);
	
	
	}
	
	
	
	
	
}
