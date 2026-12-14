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

    int result=0;

    public int maxDepth(TreeNode root) {
        if(root==null){
            return 0;
        }

        int left=maxDepth(root.left);
        int right=maxDepth(root.right);
        
        result=Math.max(result,left+right);


        // return 1+Math.max(maxDepth(root.left),maxDepth(root.right));
        return 1+Math.max(left,right);
    }    


    public int diameterOfBinaryTree(TreeNode root) {

        //  result=Math.max(maxDepth(root));
        maxDepth(root);
        
        
        // return maxDepth(root); 
        return result;

        // int result=0;

        // while(root!=null){
        //     int left=maxDepth(root.left);
        //     int right=maxDepth(root.right);
        // }

        // int result=0;
        // if(root==null){
        //     return 0;
        // }
        // return 1+Math.max(diameterOfBinaryTree(root.left),diameterOfBinaryTree(root.right));
        
    }
}
