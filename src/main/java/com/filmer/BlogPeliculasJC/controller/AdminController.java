package com.filmer.BlogPeliculasJC.controller;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.filmer.BlogPeliculasJC.entities.Pelicula;
import com.filmer.BlogPeliculasJC.service.IPeliculaService;

//import com.filmer.BlogPeliculasJC.entities.Pelicula;
///import com.filmer.BlogPeliculasJC.service.IPeliculaService;

@Controller
@RequestMapping("/admin")
public class AdminController {

	@Autowired
	private IPeliculaService iPeliculaService;

	@GetMapping("/peli-form")
	public String peliform(Model model) {

		System.out.println("============== peliform =============================== ");

		model.addAttribute("pelicula", new Pelicula());

		return "admin/peliForm";
	}

	@PostMapping("/save-peli")
	public String savePelicula(@RequestParam(name = "file", required = false) MultipartFile portada,

			@ModelAttribute Pelicula pelicula, RedirectAttributes redirect) {
		System.out.println("============== \"/save-peli =============================== "+pelicula.getTitulo());

		
		
		if (!portada.isEmpty()) {

			String ruta = "C://Temp//uploads";
			String nombreUnico = UUID.randomUUID() + " " + portada.getOriginalFilename();

			try {
				byte[] bytes = portada.getBytes();

				Path rutaAbsoluta = Paths.get(ruta + "//" + nombreUnico);
				Files.write(rutaAbsoluta, bytes);

				pelicula.setPortada(nombreUnico);

				iPeliculaService.save(pelicula);

				redirect.addFlashAttribute("peliGuardada", "Pelicula Guardada con Exito");
				System.out.println("============== peliculas desde admin =============================== "+pelicula);
				redirect.addFlashAttribute("peliPAraActor", pelicula);

			} catch (Exception e) {
				e.getCause().getMessage();
			}

		}

		System.out.println("============== redirect =============================== ");

		return "redirect:/actores/actors-form";
	}

}
