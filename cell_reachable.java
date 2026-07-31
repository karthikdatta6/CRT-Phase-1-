class Solution {
    public boolean isReachableAtTime(int sx, int sy, int fx, int fy, int t) {
      int x = Math.abs(fx - sx);
      int y = Math.abs(fy - sy);
      int m = Math.max(x,y);


      if(m==0){
        return t!=1;
      }

      return m<=t;


}
}
