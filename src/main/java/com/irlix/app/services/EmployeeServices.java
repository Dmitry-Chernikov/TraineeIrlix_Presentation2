package com.irlix.app.services;

import com.irlix.app.models.Employee;
import com.irlix.app.models.Manager;
import com.irlix.app.models.Worker;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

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
    private List<Employee> employees = new ArrayList<>();

    public List<Employee>  getAllEmployees() {
        return employees;
    }

    public Employee getEmployeeById(int id) {
        for (Employee employee : employees) {
            if (employee.getId() == id) {
                return employee;
            }
        }
        return null;
    }

    public void createEmployee(Employee employee) {
        employees.add(employee);
    }

    public void updateEmployee(Employee updatedEmployee) {
        for (Employee employee : employees) {
            if (employee.getId() == updatedEmployee.getId()) {

                employee.setName(updatedEmployee.getName());
                employee.setSurname(updatedEmployee.getSurname());
                employee.setAge(updatedEmployee.getAge());
                employee.setExperience(updatedEmployee.getExperience());

                if (employee instanceof Worker) {
                    ((Worker) employee).setSpecialization(((Worker) updatedEmployee).getSpecialization());
                    ((Worker) employee).setIdManager(((Worker) updatedEmployee).getIdManager());
                }

                if (employee instanceof Manager) {
                    ((Manager) employee).setIdWorkers(((Manager) updatedEmployee).getIdAllWorkers());
                }
                break;
            }
        }
    }

    public void deleteEmployee(int id) {
        employees.removeIf(employee -> employee.getId() == id);
    }
}
