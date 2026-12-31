class Solution {
    public boolean isCycle(int src, boolean[] vis, boolean[] recpath, int[][] edges) {
        vis[src] = true;
        recpath[src] = true;

        for(int i = 0; i < edges.length; i++){
            int v = edges[i][0];
            int u = edges[i][1];
            
            if(u == src){
                if(!vis[v]){
                    if(isCycle(v, vis, recpath, edges)){
                        return true;
                    }
                } else if(recpath[v]){
                    return true;
                }
            }
        }

        recpath[src] = false;
        return false;
    }

    public boolean canFinish(int n, int[][] edge) {
        boolean vis[] = new boolean[n];
        boolean recpath[] = new boolean[n];

        for(int i = 0; i < n; i++){
            if(!vis[i]){
                if(isCycle(i, vis, recpath, edge)){
                    return false;
                }
            }
        }

        return true;
    }
}