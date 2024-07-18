package com.irlix.app.dao;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

/**
 * Create by dmitry on 18.07.2024
 *
 * @author : Dmitry Chernikov
 * @date : 18.07.2024
 * @project : MyWepApp
 * Класс HistoryDAO
 */
@Component
public class HistoryDAO {

    List<String> history = new ArrayList<>();

    public List<String> getHistory() {
        return history;
    }

    public void addHistory(String history) {
        this.history.add(history);
    }
}
