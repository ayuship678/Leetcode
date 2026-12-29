class Solution {
    public int maxProfit(int n, int[][] edges, int[] score) {

        int[] pre = new int[n];  
        for (int[] e : edges) pre[e[1]] |= (1 << e[0]);
        
        int[] f = new int[1 << n];  
        Arrays.fill(f, -1);
        f[0] = 0;
        
        for (int s = 0; s < (1 << n); s++) {
            if (f[s] == -1) continue; 
            int pos = Integer.bitCount(s) + 1;

            for (int v = 0; v < n; v++) {
                if (((s >> v) & 1) == 0 && (s & pre[v]) == pre[v]) {
                    int nxt = s | (1 << v);   
                    f[nxt] = Math.max(f[nxt], f[s] + pos * score[v]); 
                }
            }
        }
        return f[(1 << n) - 1];
    }
}