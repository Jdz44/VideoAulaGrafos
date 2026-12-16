import java.util.*;

public class BuscaDfs {

    static Map<String, List<String>> grafo =
        new LinkedHashMap<>();

    static Set<String> visitados = new LinkedHashSet<>();

    public static void dfs(String vertice) {

        visitados.add(vertice);

        System.out.print(vertice + " ");

        for (String vizinho : grafo.get(vertice)) {

            if (!visitados.contains(vizinho)) {
                dfs(vizinho);
            }
        }
    }

    public static void main(String[] args) {

        grafo.put("A", Arrays.asList("B", "C"));
        grafo.put("B", Arrays.asList("A", "D"));
        grafo.put("C", Arrays.asList("A", "D"));
        grafo.put("D", Arrays.asList("B", "C"));

        dfs("A");
    }
}
