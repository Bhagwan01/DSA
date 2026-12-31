/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode(int x) { val = x; }
 * }
 */
class Solution {
    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        return helper(root,p,q);
    }
    public TreeNode helper(TreeNode node,TreeNode p,TreeNode q){
        if(node==null || node==p || node==q){
            return node;
        }
        if(node.left==p && node.right==q || node.left==q && node.right==p){
            return node;
        }
        TreeNode left=helper(node.left,p,q);
        TreeNode right=helper(node.right,p,q);
        if(left==null){
            return right;
        }
        if(right==null){
            return left;
        }
        return node;
    }
}