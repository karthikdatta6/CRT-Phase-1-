class Solution {
    public int maxSum(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        int s1 = Integer.MIN_VALUE;

        if(m<3||n<3){
            return -1;
        }

        for(int i=0;i<=m-3;i++){
            for(int j=0;j<=n-3;j++){
                int sum = grid[i][j] + grid[i][j+1] + grid[i][j+2] + grid[i+1][j+1] + grid[i+2][j] + grid[i+2][j+1] + grid[i+2][j+2];

                s1 = Math.max(s1,sum);
            }
        }

        return s1;
    }
}
