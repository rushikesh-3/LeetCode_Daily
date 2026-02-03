class Solution {
    public boolean isTrionic(int[] nums) {
        boolean i1 = false, d = false, i2 = false;

        for (int i = 1; i < nums.length; i++) {
            if (!d && !i2 && nums[i] > nums[i - 1]) {
                i1 = true;
            }
            else if (i1 && !i2 && nums[i] < nums[i - 1]) {
                d = true;
            }
            else if (d && nums[i] > nums[i - 1]) {
                i2 = true;
            }
            else {
                return false;
            }
        }

        return i1 && d && i2;
    }
}
