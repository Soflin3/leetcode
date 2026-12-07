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
    int maxi = Integer.MIN_VALUE;
    public int maxPathSum(TreeNode root) {
        TreeNode node = root;
        ps(root);
        return maxi;
    }
    public int ps(TreeNode node){
        if(node == null) return 0;
        int l = Math.max(0,ps(node.left));
        int r = Math.max(0,ps(node.right));
        maxi = Math.max(maxi,node.val+l+r);
        return node.val+Math.max(l,r);
    }
}