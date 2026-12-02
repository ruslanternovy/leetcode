import java.util.ArrayList;
import java.util.List;

public class DisjointSetSolver {

    static class DSU {
        private final int[] parent;

        public DSU(int n) {
            parent = new int[n];
            for (int i = 0; i < n; i++) {
                parent[i] = i;
            }
        }

        // Find the representative (root) with path compression
        public int find(int x) {
            if (parent[x] != x) {
                parent[x] = find(parent[x]);
            }
            return parent[x];
        }

        // Merge group containing x into group containing y
        // Representative of y becomes the representative of the merged group
        public void union(int x, int y) {
            int rootX = find(x);
            int rootY = find(y);
            if (rootX != rootY) {
                parent[rootX] = rootY;
            }
        }
    }

    public List<Integer> processQueries(int n, int[][] queries) {
        DSU dsu = new DSU(n);
        List<Integer> result = new ArrayList<>();

        for (int[] query : queries) {
            if (query[0] == 1) {
                dsu.union(query[1], query[2]);
            } else if (query[0] == 2) {
                result.add(dsu.find(query[1]));
            }
        }

        return result;
    }
}