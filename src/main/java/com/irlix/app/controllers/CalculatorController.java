package com.irlix.app.controllers;

import com.irlix.app.dao.HistoryDAO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.ArrayList;
import java.util.List;

/**
 * Create by dmitry on 18.07.2024
 *
 * @author : Dmitry Chernikov
 * @date : 18.07.2024
 * @project : MyWepApp
 * Класс CalculatorController
 */
@Controller()
public class CalculatorController {

    private final HistoryDAO historyDAO;

    public CalculatorController(HistoryDAO historyDAO) {
        this.historyDAO = historyDAO;
    }

    @GetMapping(value = "/start")
    public String start(){
        return "calculator/calc";
    }
    @GetMapping("/calculator")
    public String calculator(@RequestParam(value = "a" ) int a,
                             @RequestParam(value = "b") int b,
                             @RequestParam(value = "operation") String operation, Model model){


        double result;
        switch (operation){
            case "add":
                result = a + b;
                historyDAO.addHistory(a +" + " + b + " = " + result);
                break;
            case "subtract":
                result = a - b;
                historyDAO.addHistory(a +" - " + b + " = " + result);
                break;
            case "multiply":
                result = a * b;
                historyDAO.addHistory(a +" * " + b + " = " + result);
                break;
            case "divide":
                result = a / (double)b;
                historyDAO.addHistory((double)a +" + " + (double)b + " = " + result);
                break;
            default:
                result = 0;
                break;
        }

        model.addAttribute("result", result);
        model.addAttribute("historyList", historyDAO.getHistory());

        return "calculator/calc";
    }
}
