# Evaluacion SET Y MAP 
## Metodo A:filterAndSortSupplies

implemetacion usada: 
Set<LabSupply> ordenado = new TreeSet<>...

Explicacion: Para este metodo escoji utilizar Treeset por que necesitaba que los elementos se ordenenaran automaticamente y que no se duplicaran luego se ordenan por stock de mayor a menor y si es igual por el nombre del manager 


## Metodo B: groupCodesbYSock
implementacion utilizada para el map:
Map<String, Set<String>> mapa = new HashMap<>();

Implementacion utilizada para los set internos:

Set<String> bajo = new TreeSet<>();

Set<String> medio = new TreeSet<>();

Set<String> alto = new TreeSet<>();

Explicacion:
Utilicé un HashMap para agrupar los códigos según el nivel de stock y un TreeSet para que los códigos se almacenen ordenados y sin repetirse. Al recorrer la lista, cada código se agrega al grupo que le corresponde.