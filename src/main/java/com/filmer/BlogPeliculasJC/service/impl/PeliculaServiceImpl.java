package com.filmer.BlogPeliculasJC.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.filmer.BlogPeliculasJC.dao.IPeliculaDAO;
import com.filmer.BlogPeliculasJC.entities.Pelicula;
import com.filmer.BlogPeliculasJC.service.IPeliculaService;

@Service
public class PeliculaServiceImpl implements IPeliculaService{

	
	@Autowired
	private IPeliculaDAO PeliculaDAO;
	
	@Override
	public void save(Pelicula pelicula) {
		PeliculaDAO.save(pelicula);
		}

}
