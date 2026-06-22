class Solution {
    public boolean containsNearbyDuplicate(int[] nums, int k) {
        // HashMap<Integer, List<Integer>> hm = new HashMap<>();

        // for (int i = 0; i < nums.length; i++) {
        //     hm.putIfAbsent(nums[i], new ArrayList<>());
        //     hm.get(nums[i]).add(i);
        // }

        // for (List<Integer> list : hm.values()) {
        //     for (int i = 0; i < list.size() - 1; i++) {
        //         if (list.get(i + 1) - list.get(i) <= k) {
        //             return true;
        //         }
        //     }
        // }


        HashMap<Integer, Integer> hm = new HashMap<>();

        for (int i = 0; i < nums.length; i++){
            if(hm.containsKey(nums[i]) && i-hm.get(nums[i])<=k) return true;
            hm.put(nums[i],i);
        }

        return false;
    }
}