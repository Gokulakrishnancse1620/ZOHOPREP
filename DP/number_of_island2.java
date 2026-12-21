class Solution {
    public List<Integer> numOfIslands(int n, int m, int[][] A) {
      List<Integer> result=new ArrayList<>();
      int[][] grid=new int[n][m];
      int[][] direction={{0,1},{0,-1},{1,0},{-1,0}};
      for(int[] arr:A){
        grid[arr[0]][arr[1]]=1;
        boolean[][] visited=new boolean[n][m];
        int count=0;
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(grid[i][j]==1&&!visited[i][j]){
                    count++;
                    Queue<int[]> queue=new LinkedList<>();
                    queue.offer(new int[]{i,j});
                    visited[i][j]=true;
                    while(!queue.isEmpty()){
                        int[] cell=queue.poll();
                        for(int[] dir:direction){
                            int nr=cell[0]+dir[0];
                            int nc=cell[1]+dir[1];
                            if(nr>=0&&nr<n&&nc>=0&&nc<m&&grid[nr][nc]==1&&!visited[nr][nc]){
                                visited[nr][nc]=true;
                                queue.offer(new int[]{nr,nc});
                            }
                        }
                    }
                }
            }
        }
        result.add(count);
      }  
      return result;
    }
}
