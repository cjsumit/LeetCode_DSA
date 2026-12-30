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
    static boolean isTrue;
    public boolean isSameTree(TreeNode p, TreeNode q) {
        isTrue = true;
        trees(p,q);
        return isTrue;
    }
    public void trees(TreeNode p, TreeNode q){
        if(!isTrue) return;
        if(p == null && q == null) return;
        if(p == null || q == null){
            isTrue = false;
            return;
        }
        trees(p.left,q.left);
        if(p.val != q.val ) {
            isTrue = false;
            return;
        }
        trees(p.right,q.right);
    }
}