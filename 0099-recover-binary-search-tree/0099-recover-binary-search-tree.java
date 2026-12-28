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

    TreeNode first = null;
    TreeNode middle = null;
    TreeNode prev = null;
    TreeNode last = null;

    public void recoverTree(TreeNode root) {

        inorder(root);

        if(last != null){
            swap(first, last);
        } else {
            swap(first, middle);
        }
        
    }

    private void inorder(TreeNode root){

        if(root == null){
            return;
        }

        inorder(root.left);

        if(prev != null && prev.val > root.val){
            if(first == null){
                first = prev;
                middle = root;
            } else {
                last = root;
            }
        }

        prev = root;

        inorder(root.right);

    }

    private void swap(TreeNode a, TreeNode b){
        int temp = a.val;
        a.val = b.val;
        b.val = temp;
    }
}