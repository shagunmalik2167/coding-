class Solution {
    public int numIslands(char[][] grid) {
      int  n = grid.length;
      int  m = grid[0] .length;
        int count =0 ;
         for (int i = 0; i < n; i++) {
          for (int j = 0; j < m; j++) {

        if (grid[i][j] == '1') {
                    count++;
                    bfs(grid , i ,j);
        }
    }
}
return count;
    } 
public void bfs(char[][] grid , int i , int j){
  int  n = grid.length;
      int  m = grid[0] .length;
    if(i< 0 || i>= n|| j<0||j>=m){
        return ;
    }
    
    if(grid[i][j] == '0'|| grid[i][j]=='2'){
        return ;
    }
    grid[i][j] = '2';
    bfs(grid,i-1,j);
     bfs(grid,i+1,j);
      bfs(grid,i,j+1);
       bfs(grid,i,j-1);
}
}
