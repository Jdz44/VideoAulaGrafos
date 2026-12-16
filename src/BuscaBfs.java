
import java.util.*;

public class BuscaBfs {

    static Map<String, List<String>> grafo =
        new LinkedHashMap<>();

    public static void bfs(String inicio) {

        Set<String> visitados = new LinkedHashSet<>();

        Queue<String> fila = new LinkedList<>();

        visitados.add(inicio);
        fila.add(inicio);

        while (!fila.isEmpty()) {

            String vertice = fila.poll();

            System.out.print(vertice + " ");

            for (String vizinho : grafo.get(vertice)) {

                if (!visitados.contains(vizinho)) {

                    visitados.add(vizinho);
                    fila.add(vizinho);
                }
            }
        }
    }

    public static void main(String[] args) {

        grafo.put("A", Arrays.asList("B", "C"));
        grafo.put("B", Arrays.asList("A", "D"));
        grafo.put("C", Arrays.asList("A", "D"));
        grafo.put("D", Arrays.asList("B", "C"));

        bfs("A");
    }
}
