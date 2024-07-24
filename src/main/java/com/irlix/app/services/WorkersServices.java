package com.irlix.app.services;

import com.irlix.app.models.Worker;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Iterator;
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
            workers.add(worker);
            workers.get(workers.indexOf(worker)).setId(workers.indexOf(worker));
        }
    }

    public Worker readWorker (int idWorker) {
        for (Worker worker : workers) {
            if (worker.getId() == idWorker) {
                return worker;
            }
        }
        return null;
    }

    public void updateWorker (int idWorker, Worker workerNew) {
        for (Worker worker: workers) {
            if (worker.getId() == idWorker){
                workers.set(workers.indexOf(worker), workerNew);
            }
        }
    }

    public void deleteWorker (int idWorker) {
        Iterator<Worker> iterator = workers.iterator();
        while (iterator.hasNext()){
            Worker worker = iterator.next();
            if (worker.getId() == idWorker){
                iterator.remove();
            }
        }
    }

    public List<Worker> readAllWorkers () {
        return this.workers;
    }

    public List<Worker> getWorkerListIdManager (int idManager) {
        List<Worker> workersOut = new ArrayList<>();
        for (Worker worker : workers) {
            if (worker.getIdManager() == idManager) {
                workersOut.add(worker);
            }
        }
        return workersOut;
    }

    public void searchWorkersRemoveIdManager (int idManager) {
        for (Worker worker : this.workers) {
            if (worker.getIdManager() == idManager) {
                worker.setIdManager(-1);
            }
        }
    }

}
