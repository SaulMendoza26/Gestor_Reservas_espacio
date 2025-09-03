package com.gestor_reservas_espacio.controller;



import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.gestor_reservas_espacio.model.Nationality;
import com.gestor_reservas_espacio.model.User;
import com.gestor_reservas_espacio.service.UserService;

import jakarta.validation.Valid;

@Controller
@RequestMapping("/user")
public class ControllerUser {
	@Autowired
	private UserService userService;
	@RequestMapping("/registerUser")
	public String registerUser(Model model) {
		User user = new User();
		model.addAttribute("user",user);
		model.addAttribute("allNationalities", Nationality.values());
		return "registerUser";
	}
	@RequestMapping("/saveUser")
	public String saveUser(@Valid @ModelAttribute("user")User user,BindingResult bindingResult,RedirectAttributes redirectAttributes, Model model ) {
		
		if(bindingResult.hasErrors()) {
			model.addAttribute("allNationalities", Nationality.values());
			return "/registerUser";
		}
		userService.saveUserService(user);
		redirectAttributes.addFlashAttribute("messageSucefullySaveUser", "Usuario registrado con exito");
		return "redirect:/";
	}
	
	
}
