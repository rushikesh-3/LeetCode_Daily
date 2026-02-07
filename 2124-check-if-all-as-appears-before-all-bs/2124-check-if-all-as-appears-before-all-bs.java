class Solution {
    public boolean checkString(String s) {
        int i=s.indexOf('b');
        int j=s.lastIndexOf('a');
        return (i>j || i==-1 || j==-1)? true:false;
    }
}