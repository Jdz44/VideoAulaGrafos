import java.util.*;

public class ListaAdjacencia {

    public static void main(String[] args) {

        Map<String, List<String>> grafo = new LinkedHashMap<>();

        grafo.put("A", Arrays.asList("B", "C"));
        grafo.put("B", Arrays.asList("A", "D"));
        grafo.put("C", Arrays.asList("A", "D"));
        grafo.put("D", Arrays.asList("B", "C"));

        for (String vertice : grafo.keySet()) {
            System.out.println(
                vertice + " -> " + grafo.get(vertice)
            );
        }
    }
}
