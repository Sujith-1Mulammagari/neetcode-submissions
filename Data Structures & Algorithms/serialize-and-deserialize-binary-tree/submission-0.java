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

public class Codec {

    // Encodes a tree to a single string.
    // String s="";
    // Tree Strung 
    int i=0;
    public String serialize(TreeNode root) {
        StringBuilder s=new StringBuilder();
        TreetoString(s,root);
        return s.toString();
    }

    public void TreetoString(StringBuilder s,TreeNode root) {
        if(root==null) {
            s.append("N").append(",");
            return;
        }
        s.append(root.val).append(",");
        TreetoString(s,root.left);
        TreetoString(s,root.right);
    }

    public TreeNode StringtoTree(String[] data) {
        if(i>=data.length){
            return null;
        }
        if(data[i].equals("N")) {
            i++;
            return null;
        }
        TreeNode root=new TreeNode(Integer.valueOf(data[i]));
        i++;
        root.left=StringtoTree(data);
        root.right=StringtoTree(data);
        return root;
    }

    public TreeNode deserialize(String data) {
        String[] c=data.split(",");
        i=0;
        return StringtoTree(c);
    }
    // {
    //     if(root==null) {
    //         return "N";
    //     }
    //     s+=Integer.toString(root.val);
    //     s+=",";
    //     s+=serialize(root.left);
    //     s+=",";
    //     s+=serialize(root.right);
    //     s+=",";
    //     return s;

    // }

    // int i=0;
    // TreeNode t=new TreeNode(0);
    // public TreeNode construct(String[] data)
    // {
    //     if(i<data.length)
    //     {
    //         if(data[i]=="N") {
    //             i++;
    //             return null;
    //         }
    //         else{
    //             TreeNode temp=new TreeNode(Integer.valueOf(data[i]));
    //             i++;
    //             temp.left=construct(data);
    //             temp.right=construct(data);
    //             return temp;
    //         }
    //     }
    //     // return null;
    //     return t.left;

    // }
    // Decodes your encoded data to tree.
    // public TreeNode deserialize(String data) {
        // if(data.length()==0){
        //     return null;
        // }
        // char[] c=data.toCharArray();
        // if(c[0]=='N'){
        //     return null;
        // }
        // else{
        //     TreeNode root=new TreeNode<>(c[0]-'0');
        // }
        // String c[]=data.split(",");
        // t.left=construct(c);
        // return t.left;
        // for(int i=0)
    // }
}
