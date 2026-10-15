class Solution {
    public int orangesRotting(int[][] grid) {
        int m=grid.length;
        int n=grid[0].length;
        int f=0;
        Queue<int[]> q=new LinkedList<>();
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(grid[i][j]==1){
                    f++;
                }
                else if(grid[i][j]==2){
                    q.offer(new int[]{i,j});
                }
            }
        }
        if(f==0){
            return 0;
        }
        int m1=0;
        int[] dr={-1,1,0,0};
        int dc[]={0,0,-1,1};
        while(!q.isEmpty()){
            boolean re=false;
            int c=q.size();
            for(int i=0;i<c;i++){
                int[] ce=q.poll();
                int r=ce[0];
                int co=ce[1];
                for(int d=0;d<4;d++){
                    int nr=r+dr[d];
                    int nc=co+dc[d];
                if(nr>=0&&nr<grid.length&&nc>=0&&nc<grid[0].length){
                    if(grid[nr][nc]==1){
                        re=true;
                        grid[nr][nc]=2;
                        f--;
                        q.offer(new int[]{nr,nc});
                    }
                }
                }
            }
            if(re==true){
                        m1++;
                    }
        }
    return f==0?m1:-1;
    }
}