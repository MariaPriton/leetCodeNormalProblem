/**
 * Definition for a binary tree node.*/
 class TreeNode {
      int val;
      TreeNode left;
      TreeNode right;
      TreeNode() {}
      TreeNode(int val) { this.val = val; }
      TreeNode(int val, TreeNode left, TreeNode right) {
          this.val = val;
          this.left = left;
          this.right = right;
      }
 }

public class SameTree {
    public static void main(String[] args) {
        TreeNode v1 = new TreeNode(2);
        TreeNode v2 = new TreeNode(3);
        TreeNode p = new TreeNode(1,v1,v2);
        TreeNode q = new TreeNode(1,v1,v2);
        System.out.println(isSameTree(p,q));

    }

//    this is for checking jus one set of children but that is wont work multiple children
   /* public static boolean isSameTree(TreeNode p, TreeNode q) {
        if(p.left==q.left && p.right==q.right){
            return Boolean.TRUE;
        }
        else{
            return Boolean.FALSE;
        }
    }*/

      public static boolean isSameTree(TreeNode p, TreeNode q) {
        if(p==null && q==null){
            return Boolean.TRUE;
        }
        if(p==null || q==null){
            return Boolean.FALSE;
        }
        if(p.val!=q.val){
            return Boolean.FALSE;
        }
        return isSameTree(p.left,q.left) && isSameTree(p.right,q.right);
    }
}
