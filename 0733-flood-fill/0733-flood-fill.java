class Solution {
    public int[][] floodFill(int[][] image, int sr, int sc, int nc) {
     int oc = image[sr][sc];
      if (oc == nc) {
            return image;
        }
     dfs(image,sr,sc,oc, nc);
      return image;
    }

    void dfs(int[][] image, int r, int c, int oc, int nc) {
        int n = image.length;
        int m = image[0].length; 
        if (r < 0 || c < 0 || r >= n || c >= m || image[r][c] != oc) {
            return;
        }
        image[r][c] = nc;

    dfs(image, r- 1, c, oc,nc); 
    dfs(image, r+ 1, c, oc,nc); 
  dfs(image, r, c -1, oc,nc);
dfs(image, r, c +1, oc,nc); 
    }
}
