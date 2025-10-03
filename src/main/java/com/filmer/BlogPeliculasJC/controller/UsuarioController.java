package com.filmer.BlogPeliculasJC.controller;

import java.util.HashSet;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.filmer.BlogPeliculasJC.entities.Rol;
import com.filmer.BlogPeliculasJC.entities.Usuario;
import com.filmer.BlogPeliculasJC.enums.RolNombre;
import com.filmer.BlogPeliculasJC.service.RolService;
import com.filmer.BlogPeliculasJC.service.UsuarioService;

@Controller
@RequestMapping("/usuario")
public class UsuarioController {
	
	
	@Autowired
	private UsuarioService usuarioService;
	
	@Autowired
	private RolService rolService;
	
	@Autowired
	PasswordEncoder passwordEncoder;
	
	
	
	
	@GetMapping("/registro")
	public String registrar() {
		
		System.out.println(	"===========@@@@@@@@@@@ /actors-form @@@@@@@@@@@@@@@@ ==================== " );
		System.out.println("========================================= registro/registro");
		return "registro";
	}
	
	
	
	//insert into rol (id, rolNombre) values (1, 'ROLE_USER');

//	insert into rol (id, rolNombre) values (2, 'ROLE_ADMIN');
	
	
	@PostMapping("/save")
	public String saveUser(String username, String password, Model model) {
		System.out.println(	"===========@@@@@@@@@@@ /save @@@@@@@@@@@@@@@@ ==================== " );
		System.out.println("========================================= /save");
		
		System.out.println("========================================= /username "+username);

		System.out.println("========================================= /password "+password);
		
		Usuario usuario = new Usuario();
		
		usuario.setUsername(username);
		usuario.setPassword(passwordEncoder.encode(password));
		
		Rol rolUser = rolService.getByRolNombre(RolNombre.ROLE_USER).get();
		Rol rolAdmin = rolService.getByRolNombre(RolNombre.ROLE_ADMIN).get();
		
		
		Set<Rol> roles = new HashSet<>();	
		
		roles.add(rolUser);
		roles.add(rolAdmin);
		
		usuario.setRoles(roles);
		
		usuarioService.guardarUsuario(usuario);
		
		
		model.addAttribute("usuarioRegistrado","Registro completado, inicie sesion");
		
		return "login";
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
