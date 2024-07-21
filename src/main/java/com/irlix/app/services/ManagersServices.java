package com.irlix.app.services;

import com.irlix.app.models.Manager;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

/**
 * Create by dmitry on 20.07.2024
 *
 * @author : Dmitry Chernikov
 * @date : 20.07.2024
 * @project : MyWepApp
 * Класс ManagersServices
 */
@Service
public class ManagersServices {
    private final List<Manager> managers = new ArrayList<>();

    public void createManagers (Manager manager){
        if(manager != null){
            this.managers.add(manager);
            managers.get(managers.indexOf(manager)).setId(managers.indexOf(manager));
        }
    }

    public Manager readManager (int id){
        return this.managers.get(id);
    }

    public void updateManager (int id, Manager manager){
        if (manager != null && id >= 0 && id < managers.size()){
            this.managers.set(id, manager);
        }
    }

    public void deleteManager (int id){
        if (id >= 0 && id < managers.size()) {
            this.managers.remove(id);
        }
    }

    public List<Manager> readAllManagers(){
        return this.managers;
    }

    public void addIdWorker (int idWorker , int idManager){
        if (idWorker >= 0 && idWorker < managers.get(idManager).getIdWorkers().size()) {
            this.managers.get(idManager).getIdWorkers().add(idWorker);
        }

    }

    public void removeIdWorker (int idWorker, int idManager){
        if (idWorker >= 0 && idWorker < managers.get(idManager).getIdWorkers().size()) {
            this.managers.get(idManager).getIdWorkers().remove(idWorker);
        }
    }

    public List<Integer> readIdWorkers (int idManager){
        return this.managers.get(idManager).getIdWorkers();
    }
}
