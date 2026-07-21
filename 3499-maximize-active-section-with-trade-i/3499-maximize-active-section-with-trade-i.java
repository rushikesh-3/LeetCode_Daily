class Solution {
    public int maxActiveSectionsAfterTrade(String s) {
        int totalOnes = 0;
        int prevZeroCount = -1;
        int currentZeroCount = 0;
        int maxGain = 0;

        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == '1') {
                totalOnes++;
                // If we just finished a block of 0s
                if (currentZeroCount > 0) {
                    if (prevZeroCount != -1) {
                        // Calculate the gain of merging previous 0-block and current 0-block
                        maxGain = Math.max(maxGain, prevZeroCount + currentZeroCount);
                    }
                    // Current 0-block becomes the previous 0-block for the next iteration
                    prevZeroCount = currentZeroCount;
                    currentZeroCount = 0;
                }
            } else {
                // Increment size of the current 0-block
                currentZeroCount++;
            }
        }
        
        // Edge case: handle the final block of 0s if the string ends with '0'
        if (currentZeroCount > 0) {
            if (prevZeroCount != -1) {
                maxGain = Math.max(maxGain, prevZeroCount + currentZeroCount);
            }
        }

        return totalOnes + maxGain;
    }
}