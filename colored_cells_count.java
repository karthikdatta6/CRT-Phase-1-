class Solution {
    public long coloredCells(int n) {
        if(n==1){
            return 1;
        }

        long r = 1;
        long i = 1;
        
        do{
            r += 4*i;
            i++;
        }while(i<n);

        

        return r;


    }
}
