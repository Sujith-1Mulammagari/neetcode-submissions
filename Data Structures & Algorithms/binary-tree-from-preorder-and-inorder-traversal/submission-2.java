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


    int index=0;
    HashMap<Integer,Integer> map=new HashMap<>();
    public TreeNode construct(int[] pre,int left,int right) {
        if(left>right){
            return null;
        }
        TreeNode root=new TreeNode(pre[index]);
        int val=map.get(pre[index]);
        index++;
        root.left=construct(pre,left,val-1);
        root.right=construct(pre,val+1,right);
        return root;
    }


    public TreeNode buildTree(int[] preorder, int[] inorder) {

        for(int i=0;i<inorder.length;i++){
            map.put(inorder[i],i);
        }
        return construct(preorder,0,inorder.length-1);
        // int i=1,j=0;
        // HashMap<Integer,TreeNode> map=new HashMap<>();
        // TreeNode temp1=new TreeNode(pre[0]);
        // map.put(pre[0],temp1);
        // while(i<pre.length) {
        //     if(pre[i]!=in[j]) {
        //         TreeNode temp=new TreeNode(pre[i]);
        //         map.get(pre[i-1]).left=temp;
        //         map.put(pre[i],temp);
        //         i++;
        //     }
        //     else {
        //         TreeNode temp3=new TreeNode(pre[i]);
        //         map.get(pre[i-1]).left=temp3;
        //         map.put(pre[i],temp3);
        //         while(i<pre.length && j<in.length && pre[i]==in[j]) {
        //             // TreeNode temp=new TreeNode(pre[i]);
        //             // map.get(pre[i-1]).left=temp;
        //             // map.put(pre[i],temp);
        //             i++;
        //             j++;
        //             if(i<pre.length && j<in.length) {
        //                 if(map.containsKey(in[j])) {
        //                     TreeNode temp2=new TreeNode(pre[i]);
        //                     map.get(in[j]).right=temp2;
        //                     map.put(pre[i],temp2);
        //                     j++;
        //                     // 1 2 3 4
        //                     // 2 1 3 4
        //                     // 1, 2, 4, 8, 9, 5, 3, 6, 7
        //                     // 8, 4, 9, 2, 5, 1, 6, 3, 7
        //                 }
        //                 else {
        //                     temp3=new TreeNode(pre[i]);
        //                     map.get(pre[i-1]).right=temp3;
        //                     map.put(pre[i],temp3);
        //                     // i++;
        //                     j++;
        //                 }
        //             }
        //         }
        //         i++;
        //     }
        // }
        // return map.get(pre[0]);
    }
}
