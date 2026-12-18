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

    // public boolean checkright(TreeNode root,int p1) {
    //     if(root==null) {
    //         return true;
    //     }

    //     if(root.left==null && root.right==null) {
    //         return true;
    //     }


    //     if(root.left!=null) {
    //         if(root.val<=root.left.val || root.left.val<=p1){
    //             return false;
    //         }
    //         // checkleft(root.left,root.val);
    //     }


    //     if(root.right!=null) {
    //         if(root.val>=root.right.val){
    //             return false;
    //         }
    //         // checkleft(root.right,root.val);
    //     }


    //     return checkleft(root.left,root.val) && checkright(root.right,root.val);


    // }


    // public boolean checkleft(TreeNode root,int p1) {
    //     if(root==null) {
    //         return true;
    //     }

    //     if(root.left==null && root.right==null) {
    //         return true;
    //     }


    //     if(root.left!=null) {
    //         if(root.val<=root.left.val){
    //             return false;
    //         }
    //         // checkleft(root.left,root.val);
    //     }


    //     if(root.right!=null) {
    //         if(root.val>=root.right.val || root.right.val>=p1){
    //             return false;
    //         }
    //         // checkright(root.right,root.val);
    //     }

    //     return checkleft(root.left,root.val) && checkright(root.right,root.val);


    // }


    public boolean check(TreeNode root,long max,long min) {
        if(root==null) {
            return true;
        }

        if(root.val>=max || root.val<=min) {
            return false;
        }
        return check(root.left,root.val,min) && check(root.right,max,root.val);
    }

    public boolean isValidBST(TreeNode root) {




        return check(root,Integer.MAX_VALUE,Integer.MIN_VALUE) ;
        // if(root==null) {
        //     return true;
        // }

        // if(root.left==null && root.right==null) {
        //     return true;
        // }

        // if(root.left!=null) {
        //     if(root.val<=root.left.val){
        //         return false;
        //     }
        // }


        // if(root.right!=null) {
        //     if(root.val>=root.right.val){
        //         return false;
        //     }
        // }



        // return checkleft(root.left,root.val) && checkright(root.right,root.val);
        // if(root==null){
        //     return true;
        // }
        // if(root.left!=null){
        //     if(root.val<=root.left.val){
        //         return false;
        //     }
        //     // else{
        //     //     return isValidBST(root.left);
        //     // }
        // }
        // if(root.right!=null){
        //     if(root.val>=root.right.val){
        //         return false;
        //     }
        //     // else{
        //     //     return isValidBST(root.right);
        //     // }
        // }

        // return isValidBST(root.left) || isValidBST(root.right);
    }
}
