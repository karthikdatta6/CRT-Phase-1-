class Solution {
    public int[] rowAndMaximumOnes(int[][] mat) {
        int c = 0;
        int a = 0;
        int in = 0;

        int m = mat.length;
        int n = mat[0].length;

        for(int i=0;i<m;i++){
            c = 0;
            for(int j=0;j<n;j++){
                if(mat[i][j]==1){
                    c++;
        
                }
            }

                if(a<c){
                    a = c;
                    in = i;                 
                }          

        }

        return new int[]{in,a};
        
        
    }
}
