package com.irlix.app.services;

import com.irlix.app.models.Weapon;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

/**
 * Create by dmitry on 19.07.2024
 *
 * @author : Dmitry Chernikov
 * @date : 19.07.2024
 * @project : MyWepApp
 * Класс WeaponCatalog
 */
@Service // Создание сервиса для работы с каталогом оружия
public class WeaponCatalog {
    private final List<Weapon> weapons = new ArrayList<>(); // Каталог оружия

    /**
     * Конструктор класса
     */
    public void WeaponController() {
        //this.weapons = new ArrayList<>();
    }

    /**
     * Добавление оружия в каталог
     * @param weapon объект оружия
     */
    public void addWeapon(Weapon weapon) {
        if (weapon != null){
            weapons.add(weapon);
        }

        //weapons.get(weapons.indexOf(weapon)).setId(weapons.indexOf(weapon));
    }

    /**
     * Удаление оружия из каталога
     * @param weapon удаляемое оружие
     */
    public void removeWeapon(Weapon weapon) {
        weapons.remove(weapon);
    }

    /**
     * Удаление оружия из каталога
     * @param id удаляемого оружия
     */
    public void removeWeaponId(int id) {
        weapons.remove(id);
    }

    /**
     * Удаление оружия из каталога
     * @param name имя удаляемого оружия
     */
    public void removeWeapon(String name) {
        for (Weapon weapon : weapons) {
            if (weapon.getName().equals(name)) {
                weapons.remove(weapon);
            }
        }
    }

    /**
     * Получение списка оружия из каталога по имени
     * @param name получаемого оружия
     * @return конкретное оружие по имени
     */
    public Weapon getWeaponByName (String name) {
        for (Weapon weapon : weapons) {
            if (weapon.getName().equals(name)) {
                return weapon;
            }
        }
        return null;
    }

    /**
     * Получение списка всех оружий из каталога по id
     * @param id получаемого оружия
     * @return конкретное оружие по id
     */
    public Weapon getWeaponId (int id) {
        if (id < 0 || id >= weapons.size()){
            return null;
        }
        return weapons.get(id);
    }

    /**
     * Изменение оружия в каталоге по id
     * @param id нового оружия
     * @param newWeapon новое оружие
     */
    public void updateWeaponId (int id, Weapon newWeapon) {
        if (id < 0 || id >= weapons.size()){
            return;
        }
        weapons.set(id, newWeapon); // Обновляем оружие
    }

    /**
     * Изменение оружия в каталоге
     * @param oldWeapon оружие которое надо изменить
     * @param newWeapon новое оружие
     */
    public void updateWeaponName(Weapon oldWeapon, Weapon newWeapon) {
        int index = weapons.indexOf(oldWeapon);
        if (index != -1) {
            weapons.set(index, newWeapon);
        }
    }

    /**
     * Получение списка всех оружий из каталога
     * @return список всех оружий из каталога
     */
    public List<Weapon> getAllWeapons() {
        return weapons;
    }
}
