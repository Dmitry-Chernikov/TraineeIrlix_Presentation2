package com.irlix.app.controllers;

import com.irlix.app.models.Worker;
import com.irlix.app.services.WorkersServices;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

/**
 * Create by dmitry on 21.07.2024
 *
 * @author : Dmitry Chernikov
 * @date : 21.07.2024
 * @project : MyWepApp
 * Класс WorkersController
 */
@AllArgsConstructor
@Controller
//@RequestMapping("/workers")
public class WorkersController {

    private final WorkersServices workersServices;

    @GetMapping("/workers")
    public String getAllEmployees(Model model) {
        model.addAttribute("employees", workersServices.readAllWorkers());
        return "employees/workers";
    }

    @PostMapping("/workers")
    public String addEmployee(@ModelAttribute Worker worker) {
        workersServices.createWorker(worker);
        return "redirect:/workers";
    }

}
