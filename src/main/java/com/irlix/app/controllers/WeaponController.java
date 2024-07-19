package com.irlix.app.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PostMapping;

/**
 * Create by dmitry on 19.07.2024
 *
 * @author : Dmitry Chernikov
 * @date : 19.07.2024
 * @project : MyWepApp
 * Класс WeaponController
 */
@Controller
public class WeaponController {

    @GetMapping("/weapons") // получить все записи каталога
    public String weapons() {
        return  null;
    }

    @PostMapping("/weapons") // создать новую запись в каталоге
    public String createWeapon() {
        return null;
    }

    @GetMapping("/weapons/name/edit") // получение одной записи из каталога по имени
    public String editWeapon() {
        return null;
    }

    @PatchMapping("/weapons/name/") // обновление записи в каталоге по имени
    public String updateWeapon() {
        return null;
    }

    @DeleteMapping("/weapons/name/") // удаление записи из каталога по имени
    public String deleteWeapon() {
        return null;
    }

    @GetMapping("/weapons/new") // форма для создания новой записи в каталоге
    public String newFormWeapon() {
        return null;
    }

    @GetMapping("/weapons/name/edit") // форма для редактирования записи в каталоге
    public String editFormWeapon() {
        return null;
    }





}
