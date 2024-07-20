package com.irlix.app.models;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * Create by dmitry on 19.07.2024
 *
 * @author : Dmitry Chernikov
 * @date : 19.07.2024
 * @project : MyWepApp
 * Класс Weapon описывает характеристики оружия
 */
@NoArgsConstructor
@Getter
@Setter
public class Weapon {
    private int id; // идентификатор оружия
    private String name; // название оружия
    private String type; // тип оружия
    private int sizeOfAutoLoading; // размер магазина автомата заряжания

    public Weapon(int id, String name, String type, Integer sizeOfAutoLoading) {
        this.id = id;
        this.name = name;
        this.type = type;
        this.sizeOfAutoLoading = sizeOfAutoLoading;
    }

}
