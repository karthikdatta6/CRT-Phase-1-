class Solution {
    public int[] replaceElements(int[] a) {
        int m = -1;

        for(int i=a.length-1;i>=0;i--){
            int p = a[i];
            a[i] = m;
            m = Math.max(p,a[i]);
        }

        return a;

    }
}
