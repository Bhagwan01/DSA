class Solution {
    public int orangesRotting(int[][] grid) {
        int ans=0;
        Queue<int[]> q=new ArrayDeque<>();
        boolean[][] visited=new boolean[grid.length][grid[0].length];
        int[] row={-1,0,1,0};
        int[] col={0,-1,0,1};
        int fresh=0;
        for(int i=0;i<grid.length;i++){
            for(int j=0;j<grid[0].length;j++){
                if(grid[i][j]==2){
                    q.offer(new int[]{i,j});
                    visited[i][j]=true;
                }
                if(grid[i][j]==1){
                    fresh++;
                }
            }
        }
        while(!q.isEmpty()){
            int size=q.size();
            for(int k=0;k<size;k++){
                int temp[]=q.poll();
                int cr=temp[0];
                int cc=temp[1];
                for(int i=0;i<4;i++){
                    int nr=cr+row[i];
                    int nc=cc+col[i];
                    if(nr>=0 && nr<grid.length && nc>=0 && nc<grid[0].length && visited[nr][nc]==false&& grid[nr][nc]==1){
                        q.offer(new int[]{nr,nc});
                        visited[nr][nc]=true;
                        fresh--;
                    }
                }
            }
            ans++;
        }
         if(fresh>0){
                return -1;
            }
            if(ans==0) return 0;
        return ans-1;
    }
}