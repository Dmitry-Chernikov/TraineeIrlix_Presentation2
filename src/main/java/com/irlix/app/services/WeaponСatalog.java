package com.irlix.app.services;

import com.irlix.app.models.Weapon;

import java.util.ArrayList;
import java.util.List;

/**
 * Create by dmitry on 19.07.2024
 *
 * @author : Dmitry Chernikov
 * @date : 19.07.2024
 * @project : MyWepApp
 * Класс WeaponСatalog
 */
public class WeaponСatalog {
    private List<Weapon> weapons; // Каталог оружия

    public void WeaponController() {
        this.weapons = new ArrayList<>(); // Создаём динамический список оружия
    }

    public void addWeapon(Weapon weapon) {
        weapons.add(weapon);
    }

    public void removeWeapon(Weapon weapon) {
        weapons.remove(weapon);
    }

    public void updateWeapon(Weapon oldWeapon, Weapon newWeapon) {
        int index = weapons.indexOf(oldWeapon);
        if (index != -1) {
            weapons.set(index, newWeapon);
        }
    }

    public List<Weapon> getAllWeapons() {
        return weapons;
    }
}
