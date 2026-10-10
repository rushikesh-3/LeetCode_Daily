
class Solution {
    public int minInsertions(String s) {

        Stack<Character> st = new Stack<>();
        int ans = 0;
        int n = s.length();
        int cnt = 0;

        for (int i = 0; i < n; i++) {
            char ch = s.charAt(i);

            if (ch == '(') {
                if (cnt == 1) {
                    ans++;
                    cnt = 0;

                    if (!st.isEmpty()) {
                        st.pop();
                    } else {
                        ans++; // FIX: insert '(' for the unmatched ')'
                    }
                }
                st.push('(');

            } else {
                cnt++;

                if (cnt == 2) {
                    if (st.isEmpty()) {
                        ans++;
                        cnt = 0;
                    } else {
                        cnt = 0;
                        st.pop();
                    }
                }
            }
        }

        if (cnt == 1) {
            if (!st.isEmpty()) {
                ans++;
                st.pop();
            } else {
                ans += 2;
            }
        }

        ans += st.size() * 2;
        return ans;
    }
}
