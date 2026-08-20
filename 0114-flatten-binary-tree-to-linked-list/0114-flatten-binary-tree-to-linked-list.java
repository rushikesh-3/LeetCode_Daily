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
    public void flatten(TreeNode root) {
        if(root==null) return ;
        Queue<TreeNode> q=new LinkedList<>();
        solve(root,q);
        q.poll();
        while(!q.isEmpty()){
            TreeNode cur=q.poll();
            root.left=null;
            root.right=cur;
            root=cur;
        }
    }
    void solve(TreeNode root,Queue<TreeNode> q){
        if(root==null) return;
        q.offer(root);
        solve(root.left,q);
        solve(root.right,q);
    }
}