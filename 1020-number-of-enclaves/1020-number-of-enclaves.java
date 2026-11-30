class Solution {
    public int numEnclaves(int[][] grid) {
      int  n = grid.length;
      int  m = grid[0] .length;
     for (int i = 0; i < n; i++) {
            bfs(grid, i, 0);
            bfs(grid, i, m - 1);
        }

        for (int j = 0; j < m; j++) {
            bfs(grid, 0, j);
            bfs(grid, n - 1, j);
        }
        int count =0 ;
         for (int i = 0; i < n; i++) {
          for (int j = 0; j < m; j++) {

        if (grid[i][j] ==  1) {
                    count++;

        }
    }
}
return count;
    } 
public void bfs(int[][] grid , int i , int j){
  int  n = grid.length;
      int  m = grid[0] .length;
    if(i< 0 || i>= n|| j<0||j>=m){
        return ;
    }
    
    if(grid[i][j] == 0|| grid[i][j]== 2){
        return ;
    }
    grid[i][j] =  2;
    bfs(grid,i-1,j);
     bfs(grid,i+1,j);
      bfs(grid,i,j+1);
       bfs(grid,i,j-1);
}
}
