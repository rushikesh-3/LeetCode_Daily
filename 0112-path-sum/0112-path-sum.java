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
    public boolean hasPathSum(TreeNode root, int targetSum) {
        if(root==null) return false;
        
        Queue<Pair<TreeNode,Integer>> q=new LinkedList<>();

        q.add(new Pair<>(root,root.val));

        while(!q.isEmpty()){
            Pair<TreeNode,Integer> cur=q.poll();
            TreeNode key=cur.getKey();
            int sum=cur.getValue();

            if(key.left==null && key.right==null){
                if(sum==targetSum) return true;;
            }
            if(key.left!=null) q.add(new Pair<>(key.left,sum+key.left.val));
            if(key.right!=null) q.add(new Pair<>(key.right,sum+key.right.val));

        }
        return false;
    }
}