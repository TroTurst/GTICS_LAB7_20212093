package com.example.gtics.controller;

import com.example.gtics.repository.TrabajadorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class mainController {

    private final TrabajadorRepository trabajadorRepository;

    @Autowired
    public mainController(TrabajadorRepository trabajadorRepository) {
        this.trabajadorRepository = trabajadorRepository;
    }
    @GetMapping("/")
    public String listarTrabajadores(Model model) {


        model.addAttribute("trabajadores", trabajadorRepository.findAll());

        return "trabajadores";
    }
}