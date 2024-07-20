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
@RequestMapping("/weapons")
public class WeaponController {

    @Autowired
    private final WeaponCatalog weaponService;

    public WeaponController(WeaponCatalog weaponService) {
        this.weaponService = weaponService;
    }

    @GetMapping() // получить все записи каталога
    public String weapons(Model model) {
        model.addAttribute("weapons", weaponService.getAllWeapons());
        return "weapons/index";
    }

    @PostMapping() // создать новую запись в каталоге
    public String createWeapon(Weapon weapon){
        weaponService.addWeapon(weapon);
        return "redirect:/weapons";
    }

    @GetMapping("/get-name/{name}") // получение одной записи из каталога по имени
    public String editWeaponName(@PathVariable("name") String name, Model model) {
        model.addAttribute("weapon", weaponService.getWeaponByName(name));
        return "weapons/edit-weapon";
    }

    @GetMapping("/get-id/{id}") // получение одной записи из каталога по id
    public String editWeaponId(@PathVariable("id") int id, Model model) {
        model.addAttribute("weapon", weaponService.getWeaponId(id));
        return "weapons/edit-weapon";
    }

    @PatchMapping("/update") // обновление записи в каталоге по имени
    public String updateWeapon(@ModelAttribute("weapon") Weapon weapon){
        weaponService.updateWeaponId(weapon.getId(), weapon);
        return "redirect:/weapons";
    }

    @DeleteMapping("/del-id/{id}") // удаление записи из каталога по id
    public String deleteWeaponId(@PathVariable("id") int id){
        weaponService.removeWeaponId(id);
        return "redirect:/weapons";
    }

    @DeleteMapping("/del-name/{name}") // удаление записи из каталога по имени
    public String deleteWeaponName(@PathVariable("name") String name, Model model){
        weaponService.removeWeaponName(name);
        return "redirect:/weapons";
    }

    @GetMapping("/new") // форма для создания новой записи в каталоге
    public String newFormWeapon(@ModelAttribute("weapon") Weapon weapon) {
        return "weapons/add-weapon";
    }

}
