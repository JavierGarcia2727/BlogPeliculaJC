package com.filmer.BlogPeliculasJC.service;

import com.filmer.BlogPeliculasJC.entities.Actor;

public interface IActorService {
		
	void saveActor(Actor actor);
	Actor obtenerActor(Long id);
	void eliminarActor(Long id);

}
