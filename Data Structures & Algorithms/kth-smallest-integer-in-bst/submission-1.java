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
    ArrayList<Integer> arr=new ArrayList<>();
    public void a(TreeNode root,int k) {
        if(root==null){
            return ;
        }
        a(root.left,k);
        arr.add(root.val);
        if(arr.size()==k) {
            return;
        }
        a(root.right,k);
        if(arr.size()==k) {
            return;
        }
    }
    public int kthSmallest(TreeNode root, int k) {
        a(root,k);
        return arr.get(k-1);
    }
}
