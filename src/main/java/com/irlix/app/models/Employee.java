package com.irlix.app.models;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Create by dmitry on 20.07.2024
 *
 * @author : Dmitry Chernikov
 * @date : 20.07.2024
 * @project : MyWepApp
 * Класс Employee
 */
@AllArgsConstructor
@NoArgsConstructor
@Data
public class Employee {
    private int id; // Идентификатор сотрудника
    private String name; // Имя сотрудника
    private String surname; // Фамилия сотрудника
    private byte age; // Возраст сотрудника
    private byte experience; // Уровень опыта сотрудника
}
