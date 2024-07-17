package com.irlix.app.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

/**
 * Create by dmitry on 17.07.2024
 *
 * @author : Dmitry Chernikov
 * @date : 17.07.2024
 * @project : MyWepApp
 * Класс SecondController
 */
@Controller
public class SecondController {

    @GetMapping("/exit")
    public String exit() {
        return "second/exit";
    }
}
