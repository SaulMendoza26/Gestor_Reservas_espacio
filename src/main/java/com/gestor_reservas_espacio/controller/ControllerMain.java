package com.gestor_reservas_espacio.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class ControllerMain {
	@RequestMapping("/")
	public String index() {
		return "index";
	}
}
