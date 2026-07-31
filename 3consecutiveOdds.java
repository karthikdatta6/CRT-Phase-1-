class Solution {
    public boolean threeConsecutiveOdds(int[] a) {
        for(int i=0;i<a.length;i++){
            if(i<a.length-2){
                if(a[i]%2!=0 && a[i+1]%2!=0 && a[i+2]%2!=0){
                     return true;
            }
            }

        }
        return false;
    }
}
