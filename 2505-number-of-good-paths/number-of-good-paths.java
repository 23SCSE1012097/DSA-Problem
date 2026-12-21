
import java.util.*;

class Solution {
    int[] parent;
    int[] rank;

    public int numberOfGoodPaths(int[] vals, int[][] edges) {
        int n = vals.length;

        parent = new int[n];
        rank = new int[n];

        for (int i = 0; i < n; i++) {
            parent[i] = i;
            rank[i] = 1;
        }

        List<Integer>[] graph = new ArrayList[n];

        for (int i = 0; i < n; i++) {
            graph[i] = new ArrayList<>();
        }

        for (int[] edge : edges) {
            graph[edge[0]].add(edge[1]);
            graph[edge[1]].add(edge[0]);
        }

        Integer[] order = new Integer[n];

        for (int i = 0; i < n; i++) {
            order[i] = i;
        }

        Arrays.sort(order, (a, b) -> Integer.compare(vals[a], vals[b]));

        int ans = n;
        int i = 0;

        while (i < n) {
            int j = i;

            while (j < n && vals[order[j]] == vals[order[i]]) {
                j++;
            }

            for (int k = i; k < j; k++) {
                int node = order[k];

                for (int next : graph[node]) {
                    if (vals[next] <= vals[node]) {
                        union(node, next);
                    }
                }
            }

            HashMap<Integer, Integer> map = new HashMap<>();

            for (int k = i; k < j; k++) {
                int root = find(order[k]);
                map.put(root, map.getOrDefault(root, 0) + 1);
            }

            for (int count : map.values()) {
                ans += count * (count - 1) / 2;
            }

            i = j;
        }

        return ans;
    }

    private int find(int x) {
        if (parent[x] != x) {
            parent[x] = find(parent[x]);
        }
        return parent[x];
    }

    private void union(int a, int b) {
        int rootA = find(a);
        int rootB = find(b);

        if (rootA == rootB) {
            return;
        }

        if (rank[rootA] < rank[rootB]) {
            int temp = rootA;
            rootA = rootB;
            rootB = temp;
        }

        parent[rootB] = rootA;
        rank[rootA] += rank[rootB];
    }
}
