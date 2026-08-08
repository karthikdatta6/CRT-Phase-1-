class Solution {
    public int[][] matrixReshape(int[][] mat, int r, int c) {

        int m  = mat.length;
        int n = mat[0].length;

        if(m*n!=r*c){
            return mat;
        }


        int r1[][] = new int[r][c];


        for(int i=0;i<r*c;i++){
           int or = i/n;
           int oc = i%n;

           int nr = i/c;
           int nc = i%c;

           r1[nr][nc] = mat[or][oc];
        }

        return r1;
    }
}
