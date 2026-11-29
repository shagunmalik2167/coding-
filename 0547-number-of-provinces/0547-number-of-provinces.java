class Solution {
    boolean[] visited;
    public int findCircleNum(int[][] isConnected) {
        int ans = 0;
     int  n = isConnected.length;
        visited = new boolean[n];
        for(int i = 0; i< n; i++){
            if(!visited[i]){
                ans++;
                bfs(isConnected , i);

            }
        }
        return ans;
    }
    void bfs(int[][] isConnected , int curr){
        visited[curr] = true;
       for (int i = 0; i < isConnected.length; i++) {
            if(isConnected[curr][i] == 1 && !visited[i]){
                bfs(isConnected ,i);
            }
        }
    }
}