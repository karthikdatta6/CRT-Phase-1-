class Solution {
    public boolean isSameAfterReversals(int num) {
        int x = r(num);

        int y = r(x);

        if(y==num){
            return true;
        }
        return false;
    }

    int r(int num){
        int r = 0;
        while(num!=0){
            r = r*10 + num%10;
            num = num/10;
        }
        return r;
    }
}
