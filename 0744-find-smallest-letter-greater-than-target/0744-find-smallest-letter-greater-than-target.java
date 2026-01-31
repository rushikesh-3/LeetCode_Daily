class Solution {
    public char nextGreatestLetter(char[] letters, char target) {
        int n=(int)target;
        for(char c:letters){
            int num=(int)c;
            if(num>n) return c;
        }
        return letters[0];
    }
}