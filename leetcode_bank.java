class Solution {
    public int totalMoney(int n) {
        int sum = 0;
        int w = n/7;
        int r = n%7;


        int f = 28 * w + 7 * w * (w-1)/2;

        int g = r * w + r * (r + 1)/2;


        return f + g;


        



    }
}
