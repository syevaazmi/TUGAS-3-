import java.util.*;

class BFSgraph {

    private int V;
    private LinkedList<Integer> adj[];

    BFSgraph(int v) {

        V = v;

        adj = new LinkedList[v];

        for (int i = 0; i < v; i++) {
            adj[i] = new LinkedList<>();
        }
    }

    void addEdge(int v, int w) {
        adj[v].add(w);
    }

    void BFS(int start, int target) {

        boolean visited[] = new boolean[V];

        Queue<Integer> queue = new LinkedList<>();

        visited[start] = true;

        queue.add(start);

        while (!queue.isEmpty()) {

            int node = queue.poll();

            System.out.println("Mengunjungi a" + node);

            if (node == target) {

                System.out.println("Target ditemukan: a" + target);

                return;
            }

            Iterator<Integer> i = adj[node].listIterator();

            while (i.hasNext()) {

                int n = i.next();

                if (!visited[n]) {

                    visited[n] = true;

                    queue.add(n);
                }
            }
        }

        System.out.println("Target tidak ditemukan");
    }

    public static void main(String args[]) {

        BFSgraph g = new BFSgraph(10);

        g.addEdge(0,1);
        g.addEdge(0,2);

        g.addEdge(1,3);
        g.addEdge(1,4);

        g.addEdge(2,5);
        g.addEdge(2,6);

        g.addEdge(3,7);

        g.addEdge(4,8);

        g.addEdge(5,9);

        int target = 8;

        System.out.println("Pencarian BFS");

        g.BFS(0,target);

    }
}
