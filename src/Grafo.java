import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Grafo {
    private Map<String, List<String>> vertices;

    public Grafo(){
        vertices = new HashMap<>();
    }

    public void agregarVertice(String nuevo) {
        //solo agrega si no existe la clave en el Map
        vertices.putIfAbsent(nuevo , new ArrayList<>());
    }

    public void agregarArista(String a1, String a2){
        vertices.get(a1).add(a2);
        //no dirigido
        //vertices.get(a2).add(a1);
    }

    public List<String> adyacente (String vertice){
        return vertices.get(vertice);
    }

    public void imprimir(){
        for(String vertice: vertices.keySet()){
            System.out.print(vertice + " -> ");
            for (String ad: adyacente(vertice)){
                System.out.print(ad + " ");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        Grafo grafo = new Grafo();
        grafo.agregarVertice("A");
        grafo.agregarVertice("T");
        grafo.agregarVertice("X");
        grafo.agregarVertice("Z");

        grafo.agregarArista("A", "T");
        grafo.agregarArista("A", "Z");
        grafo.agregarArista("X", "Z");
        grafo.agregarArista("T", "X");
        grafo.agregarArista("A", "X");

        grafo.imprimir();


    }
}
