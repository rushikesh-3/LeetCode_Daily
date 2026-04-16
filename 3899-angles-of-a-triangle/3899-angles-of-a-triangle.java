class Solution {
    public double[] internalAngles(int[] sides) {
        Arrays.sort(sides);
        int a=sides[0],b=sides[1],c=sides[2];

        if(a+b<=c) return new double[0];
        double aa=Math.toDegrees(Math.acos((b*b+c*c-a*a)/(2.0*b*c)));
        double bb=Math.toDegrees(Math.acos((a*a+c*c-b*b)/(2.0*a*c)));
        double cc=Math.toDegrees(Math.acos((b*b+a*a-c*c)/(2.0*b*a)));

        double[] ans={aa,bb,cc};
        Arrays.sort(ans);

        return ans;
    }
}