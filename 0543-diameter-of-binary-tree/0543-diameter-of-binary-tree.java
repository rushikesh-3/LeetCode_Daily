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
    static int diaa;
    public int diameterOfBinaryTree(TreeNode root) {
        diaa=0;
        dia(root);
        return diaa;
    }
    public static int dia(TreeNode root){
        if(root==null) return 0;
        int left=dia(root.left);
        int right=dia(root.right);
        diaa=Math.max(diaa,left+right);
        return Math.max(left,right)+1;
    }
}