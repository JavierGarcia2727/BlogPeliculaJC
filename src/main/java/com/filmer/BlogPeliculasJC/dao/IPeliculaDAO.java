package com.filmer.BlogPeliculasJC.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.filmer.BlogPeliculasJC.entities.Pelicula;

@Repository
public interface IPeliculaDAO extends JpaRepository<Pelicula, Long>{

}
