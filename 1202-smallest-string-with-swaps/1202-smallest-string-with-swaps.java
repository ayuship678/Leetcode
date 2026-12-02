import java.util.List;

class Solution {
    private int[] parent;

    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        int n = s.length();
        parent = new int[n];
        int[] rank = new int[n];
        
        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }

        for (List<Integer> pair : pairs) {
            union(pair.get(0), pair.get(1), rank);
        }

        char[] chars = s.toCharArray();
        int[][] counts = new int[n][26];
        for (int i = 0; i < n; i++) {
            int root = find(i);
            counts[root][chars[i] - 'a']++;
        }

        int[] ptr = new int[n]; 
        char[] result = new char[n];
        for (int i = 0; i < n; i++) {
            int root = find(i);
            while (counts[root][ptr[root]] == 0) {
                ptr[root]++;
            }
            result[i] = (char) ('a' + ptr[root]);
            counts[root][ptr[root]]--;
        }

        return new String(result);
    }

    private int find(int x) {
        if (parent[x] != x) {
            parent[x] = find(parent[x]); 
        }
        return parent[x];
    }

    private void union(int x, int y, int[] rank) {
        int rootX = find(x);
        int rootY = find(y);
        if (rootX != rootY) {
            if (rank[rootX] < rank[rootY]) {
                parent[rootX] = rootY;
            } else if (rank[rootX] > rank[rootY]) {
                parent[rootY] = rootX;
            } else {
                parent[rootY] = rootX;
                rank[rootX]++;
            }
        }
    }
}