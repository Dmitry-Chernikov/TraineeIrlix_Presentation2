package com.irlix.app.services;

import com.irlix.app.models.Manager;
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
 * Класс ManagersServices
 */
@Service
public class ManagersServices {
    private final List<Manager> managers = new ArrayList<>();

    public void createManagers (Manager manager){
        if(manager != null){
            managers.add(manager);
            managers.get(managers.indexOf(manager)).setId(managers.indexOf(manager));
        }
    }

    public Manager readManager (int idManager){
        for (Manager manager: managers) {
            if (manager.getId() == idManager){
                return managers.get(managers.indexOf(manager));
            }
        }
        return null;
    }

    public void updateManager (int idManager, Manager managerNew){
        for (Manager manager: managers) {
            if (manager.getId() == idManager){
                managers.set(managers.indexOf(manager), managerNew);
            }
        }
    }

    public void deleteManager (int idManager){
        Iterator<Manager> iterator = managers.iterator();
        while (iterator.hasNext()) {
            Manager manager = iterator.next();
            if (manager.getId() == idManager) {
                iterator.remove();
            }
        }
    }

    public List<Manager> readAllManagers(){
        return this.managers;
    }

    public void addIdWorker (int idWorker , int idManager){
        for (Manager manager: managers) {
            if (manager.getId() == idManager){
                managers.get(managers.indexOf(manager)).addIdWorker(idWorker);
            }
        }

    }

    public void updateIdWorker (int idWorker, int idManager){
        removeIdWorker(idWorker, idManager);
        addIdWorker(idWorker, idManager);
    }

    public void removeIdWorker (int idWorker, int idManager){

        for (Manager manager : managers) {
            if (manager.getId() == idManager) {
                Iterator<Integer> iterator = manager.getIdWorkers().iterator();
                while (iterator.hasNext()){
                    Integer workerID = iterator.next();
                    if(workerID == idWorker){
                        iterator.remove();
                    }
                }
            }
        }
    }

    public List<Integer> readListIdWorkers (int idManager){
        return this.managers.get(idManager).getIdWorkers();
    }
}
