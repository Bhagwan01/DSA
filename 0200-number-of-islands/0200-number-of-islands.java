class Solution {
    public int numIslands(char[][] grid) {
        int ans=0;
        boolean[][] visited=new boolean[grid.length][grid[0].length];
        int[] row={-1,0,1,0};
        int[] col={0,1,0,-1};
        for(int i=0;i<grid.length;i++){
            for(int j=0;j<grid[0].length;j++){
                if(grid[i][j]=='1' && visited[i][j]==false){
                    dfs(i,j,visited,grid,row,col);
                    ans++;
                }
            }
        }
        return ans;
    }
    public void dfs(int r,int c,boolean[][] visited,char[][] grid,int[] row,int[] col){
        visited[r][c]=true;
        for(int i=0;i<4;i++){
            int nr=r+row[i];
            int nc=c+col[i];
            if(nr>=0 && nr<grid.length && nc>=0 && nc<grid[0].length && visited[nr][nc]==false && grid[nr][nc]=='1'){
                dfs(nr,nc,visited,grid,row,col);
            }
        }
    }
}