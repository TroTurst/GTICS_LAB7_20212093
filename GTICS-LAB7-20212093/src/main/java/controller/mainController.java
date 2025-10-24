package controller;

import entity.trabajadores;
import repository.trabajadoresRepository;
import org.springframework.stereotype.Controller;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Controller
public class mainController {

    @GetMapping("/vista")
    public String vista(){
        List<trabajadores> trabajadoresList = trabajadoresRepository();
        addAttribute("trabajadoresList", trabajadoresList);
        return "vista";
    }
}
