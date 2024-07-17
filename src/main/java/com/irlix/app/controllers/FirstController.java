package com.irlix.app.controllers;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

/**
 * Create by dmitry on 17.07.2024
 *
 * @author : Dmitry Chernikov
 * @date : 17.07.2024
 * @project : MyWepApp
 * Класс FirstController
 */
@Controller
@RequestMapping("/first")
public class FirstController {

    @GetMapping("/hello") //Идемпотентный запрос
    public String helloPage(HttpServletRequest request){
        String name = request.getParameter("name");
        String surname = request.getParameter("surname");
        System.out.printf("Hello %s %s \n", name , surname);
        return "first/hello";
    }

    @GetMapping("/goodbye")
    public String goodbyePage(@RequestParam(value = "name", required = false) String name, @RequestParam(value ="surname", required = false) String surname){
        System.out.printf("Hello %s %s \n", name , surname);
        return "first/goodbye";
    }

    @GetMapping("/mymodel")
    public String myModelPage(@RequestParam(value = "name", required = false) String name,
                              @RequestParam(value = "surname", required = false) String surname,
                              Model model){
        model.addAttribute("message", "Hello, "+name+" "+ surname);

        return "first/hello";
    }
}
