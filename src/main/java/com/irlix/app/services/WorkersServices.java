package com.irlix.app.services;

import com.irlix.app.models.Worker;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

/**
 * Create by dmitry on 20.07.2024
 *
 * @author : Dmitry Chernikov
 * @date : 20.07.2024
 * @project : MyWepApp
 * Класс WorkersServices
 */
@Service
public class WorkersServices {
    private final List<Worker> workers = new ArrayList<>();

    public void createWorker (Worker worker) {
        if (worker != null){
            this.workers.add(worker);
            workers.get(workers.indexOf(worker)).setId(workers.indexOf(worker));
        }
    }

    public Worker readWorker (int id) {
        return this.workers.get(id);
    }

    public void updateWorker (int id, Worker worker) {
        if (worker != null && id >= 0 && id < workers.size()){
            workers.set(id, worker);
        }
    }

    public void deleteWorker (int id) {
        if (id >= 0 && id < workers.size()) {
            workers.remove(id);
        }
    }

    public List<Worker> readAllWorkers () {
        return this.workers;
    }

    public List<Worker> searchWorkersIdManager (int idManager) {
        List<Worker> workers = new ArrayList<>();
        for (Worker worker : this.workers) {
            if (worker.getIdManager() == idManager) {
                workers.add(worker);
            }
        }
        return workers;
    }

}
