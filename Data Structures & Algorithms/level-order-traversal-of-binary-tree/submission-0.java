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
    public List<List<Integer>> levelOrder(TreeNode root) {
        // Queue<TreeNode> suj=new Queue<>();
        Queue<TreeNode> suj=new ArrayDeque<>();
        List<List<Integer>> ans=new ArrayList<>();
        if(root!=null){
            suj.add(root);
        }
        while(!suj.isEmpty()) {
            int n=suj.size();
            List<Integer> temp=new ArrayList<>();
            for(int i=0;i<n;i++) {
                TreeNode temp1=suj.poll();
                if(temp1.left!=null){
                    suj.add(temp1.left);
                }
                if(temp1.right!=null) {
                    suj.add(temp1.right);
                }
                temp.add(temp1.val);
            }
            ans.add(temp);
        }

        return ans;
    }
}
