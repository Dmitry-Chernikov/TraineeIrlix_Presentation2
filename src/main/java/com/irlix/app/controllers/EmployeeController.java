package com.irlix.app.controllers;

import com.irlix.app.models.Manager;
import com.irlix.app.models.Worker;
import com.irlix.app.services.ManagersServices;
import com.irlix.app.services.WorkersServices;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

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
        model.addAttribute("workers", workerServices);
        model.addAttribute("managers", managerServices);
        return "employees/employees-list";
    }
///////////////
    @GetMapping("/create/worker")
    public String showCreateFormWorker(@ModelAttribute("employee") Worker worker, Model model) {
        if (managerServices.readAllManagers().size() == 0){
            return "redirect:/employees/create/manager";
        }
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
///////////////

    @GetMapping("/get-id/Worker/{id}")
    public String showEditFormWorker(@PathVariable("id") int id, Model model){
        model.addAttribute("employee", workerServices.readWorker(id));
        model.addAttribute("managers", managerServices.readAllManagers());
        return "employees/employee-form-edit";
    }

    @GetMapping("/get-id/Manager/{id}")
    public String showEditFormManager(@PathVariable("id") int id, Model model){
        model.addAttribute("employee", managerServices.readManager(id));
        return "employees/employee-form-edit";
    }

    @PatchMapping("/edit/Worker")
    public String editEmployeeWorker(@ModelAttribute("employee") Worker worker) {
        workerServices.updateWorker(worker.getId(), worker);
        managerServices.updateIdWorker(worker.getId(), worker.getIdManager());
        return "redirect:/employees";
    }

    @PatchMapping("/edit/Manager")
    public String editEmployeeManager(@ModelAttribute("employee") Manager manager) {
        managerServices.updateManager(manager.getId(), manager);
        return "redirect:/employees";
    }
///////////////
    @DeleteMapping("/del-id/Manager/{id}")
    public String deleteEmployeeManager(@PathVariable("id") int id){
        managerServices.deleteManager(id);
        workerServices.searchWorkersRemoveIdManager(id);
        return "redirect:/employees";
    }

    @DeleteMapping("/del-id/Worker/{id}")
    public String deleteEmployeeWorker(@PathVariable("id") int id) {
        managerServices.removeIdWorker(id, workerServices.readWorker(id).getIdManager());
        workerServices.deleteWorker(id);
        return "redirect:/employees";
    }

}
