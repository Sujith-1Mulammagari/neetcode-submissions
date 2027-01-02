class Solution {
    public int orangesRotting(int[][] grid) {

        int time=0,fresh=0;
        Deque<int[]> q=new ArrayDeque<>(); 

        for(int i=0;i<grid.length;i++) {
            for(int j=0;j<grid[0].length;j++) {
                if(grid[i][j]==2) {
                    q.add(new int[]{i,j});
                }
                else if(grid[i][j]==1){
                    fresh++;
                }
            }
        }

        while(!q.isEmpty()) {
            int n=q.size();
            int f=fresh;
            for(int i=0;i<n;i++) {
                int[] k=q.poll();
                int a=k[0];
                int b=k[1];
                if(a+1<grid.length) {
                    if(grid[a+1][b]==1) {
                        fresh--;
                        q.add(new int[]{a+1,b});
                        grid[a+1][b]=2;
                    }
                }
                if(b+1<grid[0].length) {
                    if(grid[a][b+1]==1) {
                        fresh--;
                        q.add(new int[]{a,b+1});
                        grid[a][b+1]=2;
                    }
                }
                if(a>0) {
                    if(grid[a-1][b]==1) {
                        fresh--;
                        q.add(new int[]{a-1,b});
                        grid[a-1][b]=2;
                    }
                }
                if(b>0) {
                    if(grid[a][b-1]==1) {
                        fresh--;
                        q.add(new int[]{a,b-1});
                        grid[a][b-1]=2;
                    }
                }
            }
            if(f!=fresh) time++;
            // time++;
        }
        if(fresh==0) return time;
        return -1;
    }
}