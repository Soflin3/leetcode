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
    public int maxPathSum(TreeNode root) {
        TreeNode node = root;
        int[] maxi = new int[1];
        maxi[0] = Integer.MIN_VALUE;
        ps(root,maxi);
        return maxi[0];
    }
    public int ps(TreeNode node,int[] maxi){
        if(node == null) return 0;
        int l = Math.max(0,ps(node.left,maxi));
        int r = Math.max(0,ps(node.right,maxi));
        maxi[0] = Math.max(maxi[0],node.val+l+r);
        return node.val+Math.max(l,r);
    }
}