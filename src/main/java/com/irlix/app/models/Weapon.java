package com.irlix.app.models;

/**
 * Create by dmitry on 19.07.2024
 *
 * @author : Dmitry Chernikov
 * @date : 19.07.2024
 * @project : MyWepApp
 * Класс Weapon описывает характеристики оружия
 */
public class Weapon {
    private String name; // название оружия
    private String type; // тип оружия
    private int sizeOfAutoLoading; // размер магазина автомата заряжания

    public Weapon(String name, String type, int sizeOfAutoLoading) {
        this.name = name;
        this.type = type;
        this.sizeOfAutoLoading = sizeOfAutoLoading;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public int getSizeOfAutoLoading() {
        return sizeOfAutoLoading;
    }

    public void setSizeOfAutoLoading(int sizeOfAutoLoading) {
        this.sizeOfAutoLoading = sizeOfAutoLoading;
    }
}
