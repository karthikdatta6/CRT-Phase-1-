class Solution {
    public List<Integer> luckyNumbers(int[][] matrix) {
        int m = matrix.length;
        int n = matrix[0].length;
        int r = Integer.MIN_VALUE;
        int c1 = -1;
        

        ArrayList <Integer> l = new ArrayList<>();

        for(int i=0;i<m;i++){
            int r1 = Integer.MAX_VALUE;
            int c2 = -1;
            for(int j=0;j<n;j++){
                if(matrix[i][j]<r1){
                    r1 = matrix[i][j];
                    c2 = j;
                }
            }
                if(r1>r){
                    r = r1;
                    c1 = c2;
                }
                
            

        }

        for(int i=0;i<m;i++){
            if(matrix[i][c1]>r){
                return new ArrayList<>();
            }
        }

        l.add(r);
        return l;
        


    }
}
