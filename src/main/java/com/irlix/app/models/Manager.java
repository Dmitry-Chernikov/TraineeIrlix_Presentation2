package com.irlix.app.models;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

/**
 * Create by dmitry on 20.07.2024
 *
 * @author : Dmitry Chernikov
 * @date : 20.07.2024
 * @project : MyWepApp
 * Класс Manager
 */
//@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class Manager extends Employee{
   private final List<Integer> idWorkers = new ArrayList<>(); // список id работников

   public void addIdWorker(int id) {
      idWorkers.add(id);
   }

   public void setIdWorkers(int id, int idWorker) {
      idWorkers.set(id, idWorker);
   }

   public int getIdWorker(int id) {
       return idWorkers.get(id);
   }

   public void removeIdWorker(int id) {
      idWorkers.remove(id);
   }

   public void removeIdAllWorkers() {
      idWorkers.clear();
   }

   public void setIdWorkers(List<Integer> idWorkers) {
      this.idWorkers.clear();
      this.idWorkers.addAll(idWorkers);
   }

   public List<Integer> getIdAllWorkers() {
      return idWorkers;
   }
}
