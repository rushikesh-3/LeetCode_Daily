class Solution {
    public int maxArea(int[] height) {
        int n=height.length;

        int i=0,j=n-1;
        int ans=0;
        while(i<j){
            int min=Math.min(height[i],height[j]);
            ans=Math.max(ans,(min*(j-i)));
            if(min==height[i]){
                i++;
            }
            else{
                j--;
            }
        }
        return ans;
    }
}