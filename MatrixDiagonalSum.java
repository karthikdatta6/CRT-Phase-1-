class Solution {
    public int diagonalSum(int[][] mat) {
        int ps = 0;
        int os = 0;
        int sum = 0;
        int n = mat.length;

        for(int i=0;i<n;i++){
            ps += mat[i][i];
            os += mat[i][n-1-i];
        }
        if(n % 2!=0){
            sum += ps +os - mat[n/2][n/2];
        }
        else{
            sum += ps + os;
        }

        return sum;
    }
}
