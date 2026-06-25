import java.util.*;

public class Graph {
    private int V;
    private LinkedList<Integer> adjList[];
    private int[][] adjMatrix;
    private List<Edge> edges; // For Kruskal's/Prim's
    private Map<Integer, Document> docMap;

    class Edge implements Comparable<Edge> {
        int src, dest, weight;
        Edge(int s, int d, int w) { src = s; dest = d; weight = w; }
        public int compareTo(Edge compareEdge) {
            return this.weight - compareEdge.weight;
        }
    }

    public Graph(int v, Map<Integer, Document> docMap) {
        this.V = v;
        this.docMap = docMap;
        adjList = new LinkedList[v];
        adjMatrix = new int[v][v];
        edges = new ArrayList<>();
        
        for (int i = 0; i < v; ++i) {
            adjList[i] = new LinkedList<>();
            for (int j = 0; j < v; j++) {
                adjMatrix[i][j] = 0;
            }
        }
    }

    public void addEdge(int src, int dest, int weight) {
        adjList[src].add(dest);
        adjList[dest].add(src); // undirected for basic graph
        adjMatrix[src][dest] = weight;
        adjMatrix[dest][src] = weight;
        edges.add(new Edge(src, dest, weight));
    }

    // Directed edge for dependencies
    public void addDirectedEdge(int src, int dest, int weight) {
        adjList[src].add(dest);
        adjMatrix[src][dest] = weight;
        edges.add(new Edge(src, dest, weight));
    }

    public void BFS(int s) {
        boolean visited[] = new boolean[V];
        LinkedList<Integer> queue = new LinkedList<Integer>();

        visited[s] = true;
        queue.add(s);

        System.out.println("BFS Traversal (starting from doc " + s + "):");
        while (queue.size() != 0) {
            s = queue.poll();
            System.out.print(s + " ");

            Iterator<Integer> i = adjList[s].listIterator();
            while (i.hasNext()) {
                int n = i.next();
                if (!visited[n]) {
                    visited[n] = true;
                    queue.add(n);
                }
            }
        }
        System.out.println();
    }

    public void DFS(int v) {
        boolean visited[] = new boolean[V];
        System.out.println("DFS Traversal (starting from doc " + v + "):");
        DFSUtil(v, visited);
        System.out.println();
    }

    private void DFSUtil(int v, boolean visited[]) {
        visited[v] = true;
        System.out.print(v + " ");

        Iterator<Integer> i = adjList[v].listIterator();
        while (i.hasNext()) {
            int n = i.next();
            if (!visited[n])
                DFSUtil(n, visited);
        }
    }

    // Detect Cycle using DFS
    public boolean isCyclic() {
        boolean[] visited = new boolean[V];
        boolean[] recStack = new boolean[V];

        for (int i = 0; i < V; i++)
            if (isCyclicUtil(i, visited, recStack))
                return true;

        return false;
    }

    private boolean isCyclicUtil(int i, boolean[] visited, boolean[] recStack) {
        if (recStack[i]) return true;
        if (visited[i]) return false;

        visited[i] = true;
        recStack[i] = true;
        List<Integer> children = adjList[i];

        for (Integer c : children)
            if (isCyclicUtil(c, visited, recStack))
                return true;

        recStack[i] = false;
        return false;
    }

    // Kruskal's MST
    class subset { int parent, rank; };

    int find(subset subsets[], int i) {
        if (subsets[i].parent != i)
            subsets[i].parent = find(subsets, subsets[i].parent);
        return subsets[i].parent;
    }

    void Union(subset subsets[], int x, int y) {
        int xroot = find(subsets, x);
        int yroot = find(subsets, y);

        if (subsets[xroot].rank < subsets[yroot].rank)
            subsets[xroot].parent = yroot;
        else if (subsets[xroot].rank > subsets[yroot].rank)
            subsets[yroot].parent = xroot;
        else {
            subsets[yroot].parent = xroot;
            subsets[xroot].rank++;
        }
    }

    public void kruskalMST() {
        Edge result[] = new Edge[V];
        int e = 0;
        int i = 0;
        for (i = 0; i < V; ++i) result[i] = new Edge(0, 0, 0);

        Collections.sort(edges);

        subset subsets[] = new subset[V];
        for (i = 0; i < V; ++i) subsets[i] = new subset();

        for (int v = 0; v < V; ++v) {
            subsets[v].parent = v;
            subsets[v].rank = 0;
        }

        i = 0;
        while (e < V - 1 && i < edges.size()) {
            Edge next_edge = edges.get(i++);

            int x = find(subsets, next_edge.src);
            int y = find(subsets, next_edge.dest);

            if (x != y) {
                result[e++] = next_edge;
                Union(subsets, x, y);
            }
        }

        System.out.println("Edges in the constructed MST (Kruskal's):");
        int minimumCost = 0;
        for (i = 0; i < e; ++i) {
            System.out.println(result[i].src + " -- " + result[i].dest + " == " + result[i].weight);
            minimumCost += result[i].weight;
        }
        System.out.println("Minimum Cost Spanning Tree: " + minimumCost);
    }
    
    public int getV() { return V; }
    public LinkedList<Integer>[] getAdjList() { return adjList; }
    public int[][] getAdjMatrix() { return adjMatrix; }
    public List<Edge> getEdges() { return edges; }
}
