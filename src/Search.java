import java.util.*;

public abstract class Search<V> {

    protected Vertex<V> start;
    protected Set<Vertex<V>> visited;

    public Search(Vertex<V> start) {
        this.start = start;
        this.visited = new LinkedHashSet<>();
    }

    public Set<Vertex<V>> getVisited() {
        return visited;
    }
}