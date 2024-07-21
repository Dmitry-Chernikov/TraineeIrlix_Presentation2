package com.irlix.app.services;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

/**
 * Create by dmitry on 21.07.2024
 *
 * @author : Dmitry Chernikov
 * @date : 21.07.2024
 * @project : MyWepApp
 * Класс EmployeeServices
 */
@AllArgsConstructor
@Service
public class EmployeeServices {
    private final ManagersServices prsServices;
    private final WorkersServices workersServices;


}
