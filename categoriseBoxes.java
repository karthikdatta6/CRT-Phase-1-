class Solution {
    public String categorizeBox(int l, int w, int h, int m) {
        long vol = (long)l * w * h;
        
        boolean isB = (l>=10000 || w>=10000|| h>=10000)|| (vol>=1000000000);
        boolean isH = m>=100;

        if(isB && isH){
            return "Both";
        }

        if(!isB && !isH){
            return "Neither";
        }

        if(isB){
            return "Bulky";
        }

        return "Heavy";

        
    }
}
