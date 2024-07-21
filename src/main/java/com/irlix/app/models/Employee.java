package com.irlix.app.models;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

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
@Getter
@Setter
public class Employee {
    private int id; // Идентификатор сотрудника

    @NotEmpty(message = "Введите имя")
    @Size(min = 2, max = 20, message = "Длина имение должна быть от 2 до 20 символов")
    private String name; // Имя сотрудника

    @NotEmpty(message = "Введите фамилию")
    @NotEmpty(message = "Введите имя")
   private String surname; // Фамилия сотрудника

    @Min(value = 0, message = "Введите возраст больше 0")
    private byte age; // Возраст сотрудника

    @NotEmpty(message = "Введите уровень опыта в компании")
    private byte experience; // Уровень опыта сотрудника
}
