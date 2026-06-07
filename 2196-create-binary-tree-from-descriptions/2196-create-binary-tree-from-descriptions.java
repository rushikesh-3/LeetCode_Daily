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
    public TreeNode createBinaryTree(int[][] descriptions) {
        int n=descriptions.length;
        Set<Integer> children = new HashSet<>();

        for (int[] d : descriptions) {
            children.add(d[1]);
        }

        int root=-1;
        for (int[] d : descriptions) {
            if (!children.contains(d[0])) {
                root = d[0];
                break;
            }
        }
        

        HashMap<Integer,TreeNode> hm=new HashMap<>();

        for(int i=0;i<n;i++){
            int parent=descriptions[i][0];
            int child=descriptions[i][1];
            int isleft=descriptions[i][2];

            if(!hm.containsKey(parent)){
                hm.put(parent,new TreeNode(parent));
            }

            if(!hm.containsKey(child)){
                hm.put(child,new TreeNode(child));
            }

            TreeNode p=hm.get(parent);
            TreeNode c=hm.get(child);

            if(isleft==1){
                p.left=c;
            }
            else{
                p.right=c;
            }
        }
        

        return hm.get(root); 
    }
}