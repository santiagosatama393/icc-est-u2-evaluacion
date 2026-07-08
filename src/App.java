import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;

import controller.InventoryController;
import models.LabSupply;

public class App {

    public static void main(String[] args) {
        runInventory();
    }

    private static void runInventory() {
        List<LabSupply> supplies = new ArrayList<>();
        supplies.add(new LabSupply("IN-104", "Carlos", 80));
        supplies.add(new LabSupply("IN-101", "Ana", 15));
        supplies.add(new LabSupply("IN-108", "Luis", 45));
        supplies.add(new LabSupply("IN-104", "Maria", 80));
        supplies.add(new LabSupply("IN-103", "Pedro", 30));
        supplies.add(new LabSupply("IN-107", "Carlos", 8));
        supplies.add(new LabSupply("IN-102", "Sofia", 55));
        supplies.add(new LabSupply("IN-106", "Juan", 90));
        supplies.add(new LabSupply("IN-105", "Juan", 20));
        InventoryController controller = new InventoryController();
        System.out.println("===== Filtrar =====");
        Set<LabSupply> resultado = controller.filterSortSupplies(supplies, 15);
        controller.print(resultado);
        System.out.println();
        System.out.println("===== Grupos =====");
        Map<String, Set<String>> mapa = controller.groupCodesByStock(supplies);
        System.out.println("HIGH");
        for (String codigo : mapa.get("HIGH")) {
            System.out.println(codigo);
        }
        System.out.println("MEDIUM ");
        for (String codigo : mapa.get("MEDIUM")) {
            System.out.println(codigo);
        }
        System.out.println("LOW ");
        for (String codigo : mapa.get("LOW")) {
            System.out.println(codigo);
        }

    }

}