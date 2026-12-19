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
    public List<Integer> rightSideView(TreeNode root) {
        Queue<TreeNode> q=new ArrayDeque<>();
        List<Integer> suj=new ArrayList<>();
        if(root!=null) {
            q.add(root);
        }
        while(!q.isEmpty()){
            // Queue<Integer> temp=new ArrayDeque<>();
            int val=0;
            int n=q.size();
            for(int i=0;i<n;i++) {
                TreeNode p=q.poll();
                // temp.add(p.val);
                val=p.val;
                if(p.left!=null){
                    q.add(p.left);
                }
                if(p.right!=null) {
                    q.add(p.right);
                }
            }
            suj.add(val);
            // suj.add(temp.poll());
            // TreeNode p=q.poll();
            // // int
            // temp.add(p.val)
        }
        return suj; 
    }
}
