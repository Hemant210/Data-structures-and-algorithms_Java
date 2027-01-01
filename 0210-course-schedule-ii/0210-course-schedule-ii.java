import java.util.*;

class Solution {
    public boolean isCycleDFS(int src, boolean[] vis, boolean[] recpath, int[][] edges) {
        vis[src] = true;
        recpath[src] = true;

        for (int i = 0; i < edges.length; i++) {
            int v = edges[i][0];
            int u = edges[i][1];

            if (src == u) {
                if (!vis[v]) {
                    if (isCycleDFS(v, vis, recpath, edges))
                        return true;
                } else if (recpath[v])
                    return true;
            }
        }

        recpath[src] = false;
        return false;
    }

    public void toporder(int src, boolean[] vis, Stack<Integer> s, int[][] edges) {
        vis[src] = true;

        for (int i = 0; i < edges.length; i++) {
            int v = edges[i][0];
            int u = edges[i][1];

            if (src == u) {
                if (!vis[v]) {
                    toporder(v, vis, s, edges);
                }
            }
        }

        s.push(src);
    }

    public int[] findOrder(int numCourses, int[][] prerequisites) {
        boolean[] vis = new boolean[numCourses];
        boolean[] recpath = new boolean[numCourses];

        for (int i = 0; i < numCourses; i++) {
            if (!vis[i]) {
                if (isCycleDFS(i, vis, recpath, prerequisites))
                    return new int[0];
            }
        }

        Stack<Integer> s = new Stack<>();
        Arrays.fill(vis, false);

        for (int i = 0; i < numCourses; i++) {
            if (!vis[i]) {
                toporder(i, vis, s, prerequisites);
            }
        }

        int[] ans = new int[numCourses];
        int idx = 0;

        while (!s.isEmpty()) {
            ans[idx] = s.pop();
            idx++;
        }

        return ans;
    }

}