class Solution {
    public double angleClock(int hour, int minutes) {
        hour=hour%12;

        double min=minutes*6.0;
        double ho=(hour*30.0)+0.5*minutes;
        return Math.min(Math.abs(ho-min),360.0-Math.abs(ho-min));
    }
}