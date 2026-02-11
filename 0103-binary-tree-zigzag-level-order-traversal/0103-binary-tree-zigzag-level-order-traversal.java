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
    public List<List<Integer>> zigzagLevelOrder(TreeNode root) {
        
        List<List<Integer>> ls=new ArrayList<>();
        if(root==null) return ls;
        
        Queue<TreeNode> q=new LinkedList<>();
        q.offer(root);
        int j=1;
        while(!q.isEmpty()){
            int n=q.size();
            List<Integer> dup=new ArrayList<>();
            for(int i=0;i<n;i++){
                TreeNode curr=q.poll();

                if(curr.left!=null) q.offer(curr.left);
                if(curr.right!=null) q.offer(curr.right);
                dup.add(curr.val);
            }
            if(j%2==0){
                Collections.reverse(dup);
                ls.add(dup);
            }
            else{
                ls.add(dup);
            }
            j++;
        }
        return ls;
    }
}