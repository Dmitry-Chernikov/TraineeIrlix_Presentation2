package com.irlix.app.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

/**
 * Create by dmitry on 18.07.2024
 *
 * @author : Dmitry Chernikov
 * @date : 18.07.2024
 * @project : MyWepApp
 * Класс HomeController
 */
@Controller
public class HomeController {

    @GetMapping("/home")
    public String home(@RequestParam(value = "name", required = false, defaultValue = "Dmitry") String name, Model model){
        model.addAttribute("messName", name);
        return "home/index";
    }
}
