class Solution {
    public boolean isPalindrome(int n) {
        
        if (n < 0) return false;  

        int on = n;
        int r = 0;

        while (n > 0) {
            int p = n % 10;
            r = (r * 10) + p;
            n /= 10;
        }

        return on == r;
    

    }
}
