package Main; 

import modelo.LabSupply;

import java.util.*;



public class Main {
    public static void main(String[] args) {

        List<LabSupply> supplies = new ArrayList<>();

        supplies.add(new LabSupply("IN-205-104", "Ana Torres", 80));
        supplies.add(new LabSupply("IN-201-101", "Luis Mora", 15));
        supplies.add(new LabSupply("IN-208-108", "Carlos Vega", 45));
        supplies.add(new LabSupply("in-205-104", "Ana Torres", 80)); 
        supplies.add(new LabSupply("IN-203-103", "Luis Andrade", 30));
        supplies.add(new LabSupply("IN-207-107", "Mateo Rojas", 8));
        supplies.add(new LabSupply("IN-202-102", "Sofia Cordero", 55));
        supplies.add(new LabSupply("IN-206-106", "Carlos Mendez", 90));
        supplies.add(new LabSupply("IN-204-105", "Ana Molina", 20));

        InventoryController controller = new InventoryController();

       
        System.out.println("=== filterAndSortSupplies (minimumStock = 20) ===");
        Set<LabSupply> filtrados = controller.filterAndSortSupplies(supplies, 20);
        for (LabSupply s : filtrados) {
            System.out.println(s.getCode() + " - " + s.getManager() + " - stock: " + s.getStock());
        }

        System.out.println("\n=== groupCodesByStock ===");
        Map<String, Set<String>> grupos = controller.groupCodesByStock(supplies);
        for (Map.Entry<String, Set<String>> entry : grupos.entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }
    }
}
       

        
        
    