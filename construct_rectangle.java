class Solution {
    public int[] constructRectangle(int area) {

        int a[] = new int[2];
        int d = Integer.MAX_VALUE;
        
        
        for(int i=1;i*i<=area;i++){
            if(area%i==0){
               
            int f1 = i;
            int f2 = area/i;

            if(d>f2 - f1){
                d = f2 - f1;
                a[0] = f2;
                a[1] = f1;
            }
            
        }
        
    }
    return a;
    }
}
