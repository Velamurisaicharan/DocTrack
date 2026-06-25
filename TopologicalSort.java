import java.util.*;

public class TopologicalSort {
    public void topologicalSort(Graph graph) {
        int V = graph.getV();
        Stack<Integer> stack = new Stack<>();
        boolean visited[] = new boolean[V];

        for (int i = 0; i < V; i++)
            visited[i] = false;

        for (int i = 0; i < V; i++)
            if (!visited[i])
                topologicalSortUtil(i, visited, stack, graph.getAdjList());

        System.out.println("Topological Sort (Workflow Ordering):");
        while (!stack.empty())
            System.out.print(stack.pop() + " ");
        System.out.println();
    }

    private void topologicalSortUtil(int v, boolean visited[], Stack<Integer> stack, LinkedList<Integer>[] adj) {
        visited[v] = true;
        Integer i;

        Iterator<Integer> it = adj[v].iterator();
        while (it.hasNext()) {
            i = it.next();
            if (!visited[i])
                topologicalSortUtil(i, visited, stack, adj);
        }

        stack.push(new Integer(v));
    }
}
