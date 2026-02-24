public class SymmetricTree {

    /*      1
         /     \
        2       2
      /   \   /   \
     3     4 4     3
    / \       / \
   5   6     6   5
    // Build complex symmetric tree
        TreeNode root = new TreeNode(1);

        root.left = new TreeNode(2);
        root.right = new TreeNode(2);

        root.left.left = new TreeNode(3);
        root.left.right = new TreeNode(4);

        root.right.left = new TreeNode(4);
        root.right.right = new TreeNode(3);

        root.left.left.left = new TreeNode(5);
        root.left.left.right = new TreeNode(6);

        root.right.right.left = new TreeNode(6);
        root.right.right.right = new TreeNode(5);
*/



    /*      1
         /     \
        2       2
      /   \   /   \
     3     4 4     3
    / \       / \
   5   6     6   7   <-- changed last node to 7
    // Build complex non-symmetric tree
        TreeNode root = new TreeNode(1);

        root.left = new TreeNode(2);
        root.right = new TreeNode(2);

        root.left.left = new TreeNode(3);
        root.left.right = new TreeNode(4);

        root.right.left = new TreeNode(4);
        root.right.right = new TreeNode(3);

        root.left.left.left = new TreeNode(5);
        root.left.left.right = new TreeNode(6);

        root.right.right.left = new TreeNode(6);
        root.right.right.right = new TreeNode(7); // asymmetry here
*/
    public static void main(String[] args) {
        // Build complex non-symmetric tree
        TreeNode root = new TreeNode(1);

        root.left = new TreeNode(2);
        root.right = new TreeNode(2);

        root.left.left = new TreeNode(3);
        root.left.right = new TreeNode(4);

        root.right.left = new TreeNode(4);
        root.right.right = new TreeNode(3);

        root.left.left.left = new TreeNode(5);
        root.left.left.right = new TreeNode(6);

        root.right.right.left = new TreeNode(6);
        root.right.right.right = new TreeNode(7); // asymmetry here
        System.out.println(isSymmetric(root));
    }

    public static boolean isSymmetric(TreeNode root) {
        if(root==null){
            return true;
        }
        return isMirror(root.left,root.right);
    }
    private static boolean isMirror(TreeNode t1, TreeNode t2) {
        if (t1 == null && t2 == null) return true;
        if (t1 == null || t2 == null) return false;

        return (t1.val == t2.val)
                && isMirror(t1.left, t2.right)
                && isMirror(t1.right, t2.left);
    }
}
