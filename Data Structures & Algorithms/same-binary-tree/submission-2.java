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

    // public static void in(ArrayList<Integer> arr,TreeNode a)
    // {
    //     if(a==null)
    //     {
    //         arr.add(-1);
    //         return;
    //     }
    //     in(arr,a.left);
    //     arr.add(a.val);
    //     in(arr,a.right);
    // }

    public boolean isSameTree(TreeNode p, TreeNode q) {

        if(p==null && q==null)
        {
            return true;
        }
        if(p==null || q==null || p.val!=q.val)
        {
            return false;
        }

        return isSameTree(p.left,q.left)&&isSameTree(q.right,p.right);
        // ArrayList<Integer> arr1=new ArrayList();
        // ArrayList<Integer> arr2=new ArrayList();
        // in(arr1,p);
        // in(arr2,q);
        // return arr1.equals(arr2);
        
    }
}