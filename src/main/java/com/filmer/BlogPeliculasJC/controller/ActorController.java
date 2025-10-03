package com.filmer.BlogPeliculasJC.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.SessionAttributes;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.filmer.BlogPeliculasJC.entities.Actor;
import com.filmer.BlogPeliculasJC.entities.Pelicula;
import com.filmer.BlogPeliculasJC.service.IActorService;

@Controller
@RequestMapping("/actores")
@SessionAttributes("/peliPAraActor") // se usa para no perder el valor del combox al guardar los actores y retorne al
										// formulario
public class ActorController {

	@Autowired
	private IActorService actorService;

	@GetMapping("/actors-form")
	public String ActorsForm(Actor actor, Model model, @ModelAttribute("peliPAraActor") Pelicula pelicula) {

		
		System.out.println(	"===========@@@@@@@@@@@ /actors-form @@@@@@@@@@@@@@@@ ==================== " + pelicula.getTitulo());
		
		model.addAttribute("actor", new Actor());

		model.addAttribute("film", pelicula);

		return "admin/actorsForm";
	}


	
	 	@PostMapping("/guardarActor")
	public String saveActors(@ModelAttribute Actor actor, RedirectAttributes redirect, Model model
			) {
		
	Pelicula pelicula= actor.getPelicula();
		
		System.out.println(
				"===========@@@@@@@@@@@@@@@@@@@@@@@@@@@ ==================== " + actor.getPelicula().getTitulo());
		actorService.saveActor(actor);

		redirect.addFlashAttribute("peliPAraActor", pelicula);
		redirect.addFlashAttribute("peliGuardada", "Actor Guardado con exito");

		
		//redirect.addFlashAttribute("peliPAraActor", pelicula);
		System.out.println("=========== save save save save 2 ====================");
		return "redirect:/actores/actors-form";
	}

}
