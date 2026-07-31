class Solution {
    public double angleClock(int hour, int minutes) {
        int h1 = hour % 12;

        double angle = Math.abs(30*h1 - 5.5*minutes);

        return Math.min(angle,360 - angle);

    }
}
