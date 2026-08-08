class Solution {
    public void rotate(int[][] matrix) {
        int m = matrix.length;
        int n = matrix[0].length;

        for(int i=0;i<m;i++){
            for(int j = i+1;j<m;j++){
                int t1 = matrix[i][j];
                matrix[i][j] = matrix[j][i];
                matrix[j][i] = t1;
            }
        }

        
            for(int i=0;i<m;i++){
                int l = 0;
                int r = m-1;

                while(l<r){
                    int t2 = matrix[i][l];
                    matrix[i][l] = matrix[i][r];
                    matrix[i][r] = t2;

                    l++;
                    r--;
                }                
            }
        
    }
}
