package com.irlix.app.controllers;

import com.irlix.app.models.Manager;
import com.irlix.app.models.Worker;
import com.irlix.app.services.ManagersServices;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

/**
 * Create by dmitry on 21.07.2024
 *
 * @author : Dmitry Chernikov
 * @date : 21.07.2024
 * @project : MyWepApp
 * Класс ManagerController
 */
@AllArgsConstructor
@Controller
//@RequestMapping("/managers")
public class ManagerController {

    private final ManagersServices managersServices;

    @GetMapping("/managers")
    public String getAllManagers(Model model) {
        model.addAttribute("managers", managersServices.readAllManagers());
        return "employees/managers";
    }

    @PostMapping("/managers")
    public String addManager(@ModelAttribute Manager manager) {
        managersServices.createManagers(manager);
        return "redirect:/managers";
    }

    @PostMapping("/managers/{managerId}/addWorker")
    public String addWorkerToManager(@PathVariable int managerId, @ModelAttribute Worker worker) {
        managersServices.addIdWorker(managerId, worker.getId());
        worker.setIdManager(managerId);
        return "redirect:/managers";
    }

}
