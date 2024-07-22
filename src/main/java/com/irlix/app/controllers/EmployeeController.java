package com.irlix.app.controllers;

import com.irlix.app.models.Manager;
import com.irlix.app.models.Worker;
import com.irlix.app.services.ManagersServices;
import com.irlix.app.services.WorkersServices;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

/**
 * Create by dmitry on 21.07.2024
 *
 * @author : Dmitry Chernikov
 * @date : 21.07.2024
 * @project : MyWepApp
 * Класс EmployeeController
 */
@AllArgsConstructor
@Controller
@RequestMapping("/employees")
public class EmployeeController {

    private final ManagersServices managerServices;
    private final WorkersServices workerServices;

    @GetMapping()
    public String getAllEmployees(Model model) {
        model.addAttribute("workers", workerServices.readAllWorkers());
        model.addAttribute("managers", managerServices.readAllManagers());
        return "employees/employees-list";
    }

    @GetMapping("/create/worker")
    public String showCreateFormWorker(@ModelAttribute("employee") Worker worker, Model model) {
        model.addAttribute("managers", managerServices.readAllManagers());
        return "employees/employee-form";
    }

    @GetMapping("/create/manager")
    public String showCreateFormManager(@ModelAttribute("employee")Manager manager, Model model) {
        model.addAttribute("workers", workerServices.readAllWorkers());
        return "employees/employee-form";
    }

    @PostMapping("/create/Worker")
    public String createEmployeeWorker(@ModelAttribute("employee") Worker worker) {
        workerServices.createWorker(worker);
        managerServices.addIdWorker(worker.getId(), worker.getIdManager());
        return "redirect:/employees";
    }

    @PostMapping("/create/Manager")
    public String createEmployeeManager(@ModelAttribute("employee") Manager manager) {
        managerServices.createManagers(manager);
        return "redirect:/employees";
    }

}
