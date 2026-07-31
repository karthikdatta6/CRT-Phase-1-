class Solution {
    public boolean validMountainArray(int[] a) {
        int n = a.length;

        if(n<3){
            return false;
        }

        int i = 0;

        while(i<n-1 && a[i]<a[i+1]){
            i++;
        }

        if(i==0||i==n-1){
            return false;
        }

        while(i<n-1 && a[i]>a[i+1]){
            i++;
        }

        if(i==n-1){
            return true;
        }
        return false;
    }
}
