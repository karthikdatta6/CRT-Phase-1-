class Solution {
    public int countDigits(int num) {
        int t = num;
        int c = 0;

        while(num!=0){
            int p = num%10;
            if(t%p == 0){
                c++;
            }
            num = num/10;
        }

        return c;
    }
}
