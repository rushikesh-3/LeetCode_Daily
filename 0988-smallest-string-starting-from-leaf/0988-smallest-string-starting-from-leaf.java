/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
class Solution {
    String ans=null;
    public String smallestFromLeaf(TreeNode root) {
        if(root==null) return null;
        helper(root,new StringBuilder());
        return ans;
    }

    private void helper(TreeNode root,StringBuilder sb){
        if(root==null) return ;
        int n=sb.length();
        char c=(char)('a'+root.val);
        sb.append(c);
        if(root.left==null && root.right==null){
            sb.reverse();
            String curr=sb.toString();
            if(ans==null || curr.compareTo(ans)<0){
                ans=curr;
            }
            sb.reverse();
        }
        helper(root.left,sb);
        helper(root.right,sb);
        sb.setLength(n);
    }
}