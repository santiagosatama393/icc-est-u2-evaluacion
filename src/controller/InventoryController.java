package controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;

import models.LabSupply;

public class InventoryController {
  public Set<LabSupply> filterSortSupplies(List<LabSupply> supplies, int minimumStock) {
    Set<LabSupply> ordenado = new TreeSet<>(
        (c1, c2) -> {
          if (c1.getCode().equalsIgnoreCase(c2.getCode())
              && c1.getStock() == c2.getStock()) {
            return 0;
          }
          if (Integer.compare(c2.getStock(), c1.getStock()) != 0) {
            return Integer.compare(c2.getStock(), c1.getStock());
          }
          return c1.getManager().compareToIgnoreCase(c2.getManager());
        });
    for (LabSupply supply : supplies) {
      if (supply.getStock() >= minimumStock) {
        ordenado.add(supply);
      }
    }
    return ordenado;
  }

  public Map<String, Set<String>> groupCodesByStock(List<LabSupply> supplies) {
    Map<String, Set<String>> mapa = new HashMap<>();
    Set<String> low = new TreeSet<>();
    Set<String> medium = new TreeSet<>();
    Set<String> high = new TreeSet<>();
    for (LabSupply supply : supplies) {
      String codigo = supply.getCode().split("-")[1];
      if (supply.getStock() < 10) {
        low.add(codigo);
      } else if (supply.getStock() <= 30) {
        medium.add(codigo);
      } else {
        high.add(codigo);
      }
    }
    mapa.put("HIGH", high);
    mapa.put("MEDIUM", medium);
    mapa.put("LOW", low);
    return mapa;
  }

  public void print(Set<LabSupply> supplies) {
    for (LabSupply supply : supplies) {
      System.out.println(supply);
    }
  }

}