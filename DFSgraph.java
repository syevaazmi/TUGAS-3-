import java.util.*;

class DFSgraph {

    private int V;
    private LinkedList<Integer> adj[];

    // Constructor
    DFSgraph(int v) {

        V = v;

        adj = new LinkedList[v];

        for (int i = 0; i < v; i++) {
            adj[i] = new LinkedList<>();
        }
    }

    // Menambahkan hubungan antar node
    void addEdge(int v, int w) {
        adj[v].add(w);
    }

    // Fungsi DFS untuk pencarian
    boolean DFSutil(int node, boolean visited[], int target) {

        visited[node] = true;

        System.out.println("Mengunjungi a" + node);

        // Jika target ditemukan
        if (node == target) {

            System.out.println("Target ditemukan : a" + target);

            return true;
        }

        Iterator<Integer> i = adj[node].listIterator();

        while (i.hasNext()) {

            int n = i.next();

            if (!visited[n]) {

                if (DFSutil(n, visited, target)) {

                    return true;
                }
            }
        }

        return false;
    }

    // Menjalankan DFS
    void DFS(int start, int target) {

        boolean visited[] = new boolean[V];

        if (!DFSutil(start, visited, target)) {

            System.out.println("Target tidak ditemukan");
        }
    }

    public static void main(String args[]) {

        DFSgraph g = new DFSgraph(10);

        // Membuat relasi node

        g.addEdge(0, 1);
        g.addEdge(0, 2);

        g.addEdge(1, 3);
        g.addEdge(1, 4);

        g.addEdge(2, 5);
        g.addEdge(2, 6);

        g.addEdge(3, 7);

        g.addEdge(4, 8);

        g.addEdge(5, 9);

        int target = 8;

        System.out.println("Pencarian DFS");
        System.out.println("Target = a" + target);

        g.DFS(0, target);

    }
}