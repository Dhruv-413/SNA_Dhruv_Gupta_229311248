import java.util.*;

public class EulerTour {
    private int V;
    private List<List<Integer>> adj;

    public EulerTour(int v) {
        V = v;
        adj = new ArrayList<>();
        for (int i = 0; i < v; i++)
            adj.add(new ArrayList<>());
    }

    void addEdge(int u, int v) {
        adj.get(u).add(v);
        adj.get(v).add(u);
    }

    boolean isEulerian() {
        for (int i = 0; i < V; i++) {
            if (adj.get(i).size() % 2 != 0)
                return false;
        }
        return true;
    }

    void printEulerTour(int start) {
        System.out.print("Euler Tour: ");
        dfs(start);
        System.out.println();
    }

    private void dfs(int u) {
        while (!adj.get(u).isEmpty()) {
            int v = adj.get(u).get(0);
            adj.get(u).remove((Integer) v);
            adj.get(v).remove((Integer) u);
            dfs(v);
        }
        System.out.print(u + " ");
    }

    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.println("Enter number of vertices:");
            int V = sc.nextInt();
            EulerTour g = new EulerTour(V);

            System.out.println("Enter number of edges:");
            int E = sc.nextInt();
            System.out.println("Enter each edge as: u v (space separated)");

            for (int i = 0; i < E; i++) {
                int u = sc.nextInt();
                int v = sc.nextInt();
                g.addEdge(u, v);
            }

            System.out.println("\nChecking if graph is Eulerian...");
            if (g.isEulerian()) {
                System.out.println("Graph has an Euler Tour!");
                System.out.println("Enter the starting vertex:");
                int start = sc.nextInt();
                g.printEulerTour(start);
            } else {
                System.out.println("Graph does NOT have an Euler Tour.");
            }
        }
    }
}

// 4
// 4
// 0 1
// 1 2
// 2 3
// 3 0
// 0

// 4
// 5
// 0 1
// 1 2
// 2 3
// 3 0
// 0 2
// 0
