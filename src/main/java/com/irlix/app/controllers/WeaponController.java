package com.irlix.app.controllers;

import com.irlix.app.models.Weapon;
import com.irlix.app.services.WeaponCatalog;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

/**
 * Create by dmitry on 19.07.2024
 *
 * @author : Dmitry Chernikov
 * @date : 19.07.2024
 * @project : MyWepApp
 * Класс WeaponController
 */
//@AllArgsConstructor
@Controller
//@RequestMapping("/catalog")
public class WeaponController {

    @Autowired
    private final WeaponCatalog weaponService;

    public WeaponController(WeaponCatalog weaponService) {
        this.weaponService = weaponService;
    }


    @GetMapping("/weapons") // получить все записи каталога
    public String weapons(Model model) {
        model.addAttribute("weapons", weaponService.getAllWeapons());
        //model.addAttribute("weapon", new Weapon("qw", "qw", 0));
        return "weapons/index";
    }

    @PostMapping("/weapons") // создать новую запись в каталоге
    public String createWeapon(@RequestParam(value = "name" ) String name,
                               @RequestParam(value = "type" ) String type,
                              @RequestParam(value = "sizeOfAutoLoading" ) int sizeOfAutoLoading, Model model) {
    //public String createWeapon(Weapon weapon){

        weaponService.addWeapon(new Weapon(name, type, sizeOfAutoLoading));
        //model.addAttribute("weapons", weaponService.getAllWeapons());
        return "redirect:/weapons";
    }

    @GetMapping("/weapons/{name}") // получение одной записи из каталога по имени
    public String editWeaponName(@PathVariable("name") String name, Model model) {
        model.addAttribute("weapon", weaponService.getWeaponByName(name));
        return null;
    }

    @GetMapping("/weapons/{id}") // получение одной записи из каталога по имени
    public String editWeaponId(@PathVariable("name") int id, Model model) {
        model.addAttribute("weapon", weaponService.getWeaponId(id));
        return null;
    }

    @PatchMapping("/weapons/{name}") // обновление записи в каталоге по имени
    public String updateWeapon(@PathVariable("name") String name, Model model){
        return null;
    }

    @DeleteMapping("/weapons/{id}") // удаление записи из каталога по имени
    public String deleteWeaponId(@PathVariable("id") int id, Model model){
        weaponService.removeWeaponId(id);
        model.addAttribute("weapons", weaponService.getAllWeapons());
        return null;
    }
    @DeleteMapping("/weapons/{name}") // удаление записи из каталога по имени
    public String deleteWeaponName(@PathVariable("name") String name, Model model){
        return null;
    }

    @GetMapping("/weapons/new") // форма для создания новой записи в каталоге
    public String newFormWeapon(Model model) {
        return "weapons/add-weapon";
    }

    @GetMapping("/weapons/edit") // форма для редактирования записи в каталоге
    public String editFormWeapon(Model model) {
        return null;
    }





}
