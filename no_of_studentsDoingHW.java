class Solution {
    public int busyStudent(int[] s, int[] e, int q) {
        int s1 = s.length;
        int s2 = e.length;
        int c = 0;

        for(int i=0;i<s1;i++){
            for(int j = 0;j<s2;j++){
                if(s[i]<=q &&q<=e[i] &&i==j){
                    c++;
                }
                
            }
        }
        return c;
    }
}
