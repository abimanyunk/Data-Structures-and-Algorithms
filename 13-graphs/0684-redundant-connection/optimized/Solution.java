class Solution {
    public int[] findRedundantConnection(int[][] edges) {
        int[] parent = new int[edges.length + 1], size = new int[parent.length];
        for (int i = 1; i < parent.length; i++) {
            parent[i] = i;
            size[i] = 1;
        }
        for (int[] edge : edges) {
            int a = root(parent, edge[0]), b = root(parent, edge[1]);
            if (a == b) return edge.clone();
            // The smaller component attaches beneath the larger root.
            if (size[a] < size[b]) {
                int saved = a;
                a = b;
                b = saved;
            }
            parent[b] = a;
            size[a] += size[b];
        }
        throw new IllegalArgumentException("No redundant edge");
    }
    private int root(int[] parent, int x) {
        while (x != parent[x]) {
            parent[x] = parent[parent[x]];
            x = parent[x];
        }
        return x;
    }
}
