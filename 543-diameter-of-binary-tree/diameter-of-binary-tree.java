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
    public int diameterOfBinaryTree(TreeNode root) {
        TreeNode node = root;
        int[] max = new int[1];
        max[0] = 0;
        dia(node,max);
        return max[0];
    }
    public int dia(TreeNode node,int[] max){
        if(node == null) return 0;

        int l = dia(node.left,max);
        int r = dia(node.right,max);

        max[0] = Math.max(max[0],l+r);

        return 1+Math.max(l,r);
    }
}