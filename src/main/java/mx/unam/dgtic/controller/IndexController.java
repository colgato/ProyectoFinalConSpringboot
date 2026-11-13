package mx.unam.dgtic.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

@Controller
public class IndexController {

    @RequestMapping(value = "/", method= RequestMethod.GET)
    public String index(Model model){ //te manda al index cuando estas en /
        model.addAttribute("redireccion", "Redirigiendo a CVI APP");
        return "index";
    }

    @RequestMapping(value = "home", method= RequestMethod.GET)
    public String home(Model model){
        model.addAttribute("mensajeBienvenida", "Bienvenido a CVI");
        return "home/home";
    }
}
