class Solution {
    public List<Integer> getRow(int rowIndex) {

        List<Integer> ans = new ArrayList<>();
        ans.add(1);

        for (int row = 1; row <= rowIndex; row++) {

            ans.add(1);

            for (int i = ans.size() - 2; i > 0; i--) {
                ans.set(i, ans.get(i) + ans.get(i - 1));
            }
        }

        return ans;
    }
}