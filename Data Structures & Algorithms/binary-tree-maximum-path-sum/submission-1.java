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
    int max=Integer.MIN_VALUE;
    public int maxPathSum1(TreeNode root) {
        if(root==null){
            return 0;
        }
        int l=maxPathSum1(root.left);
        int r=maxPathSum1(root.right);
        int m=Math.max(l,Math.max(r,l+r));
        int max1=Math.max(root.val,root.val+m);
        max=Math.max(max,max1);
        return Math.max(root.val+l,Math.max(root.val+r,root.val));
        
    }
    public int maxPathSum(TreeNode root) {
        maxPathSum1(root);
        return max;
    }
}
