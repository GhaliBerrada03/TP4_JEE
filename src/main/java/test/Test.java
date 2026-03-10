package test;

import entities.Machine;
import entities.Salle;
import services.MachineService;
import services.SalleService;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;

public class Test {

    public static void main(String[] args) {
        SalleService salleService = new SalleService();
        MachineService machineService = new MachineService();

        Salle salle1 = new Salle(1, new ArrayList<>(), "A1");
        Salle salle2 = new Salle(2, new ArrayList<>(), "B2");
        salleService.create(salle1);
        salleService.create(salle2);

        Machine machine1 = new Machine(salleService.findById(1), "M123", new Date(), 1);
        Machine machine2 = new Machine(salleService.findById(2), "M124", new Date(), 2);
        machineService.create(machine1);
        machineService.create(machine2);

        for (Salle salle : salleService.findAll()) {
            System.out.println("Salle: " + salle.getCode());
            for (Machine machine : salle.getMachines()) {
                System.out.println("  Machine: " + machine.getRef());
            }
        }

        Calendar cal = Calendar.getInstance();
        cal.set(2010, Calendar.JANUARY, 1);
        Date d1 = cal.getTime(); // 1er janvier 2010
        Date d2 = new Date();    // Date actuelle

        System.out.println("Machines achetées entre " + d1 + " et " + d2 + ":");
        for (Machine m : machineService.findBetweenDate(d1, d2)) {
            System.out.println(m.getRef() + " achetée le " + m.getDateAchat());
        }
    }
}