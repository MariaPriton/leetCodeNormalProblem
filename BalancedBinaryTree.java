
public class BalancedBinaryTree {
    /*🧩 Algorithm
Function: isBalanced(root)
Call checkHeight(root).

If the result is -1, return False (tree is not balanced).

Otherwise, return True (tree is balanced).

Function: checkHeight(node)
Base case:

If node == null, return 0 (an empty tree has height 0).

Recursive case:

Compute leftHeight = checkHeight(node.left).

If leftHeight == -1, return -1 immediately (left subtree is unbalanced).

Compute rightHeight = checkHeight(node.right).

If rightHeight == -1, return -1 immediately (right subtree is unbalanced).

Balance check at current node:

If abs(leftHeight - rightHeight) > 1, return -1 (current node is unbalanced).

Return height if balanced:

Otherwise, return 1 + max(leftHeight, rightHeight) (height of current node).

🔎 Key Points
The algorithm uses post‑order traversal (process children before parent).

-1 is used as a sentinel value to indicate imbalance.

Each node is visited once → O(n) time complexity.

Height is computed alongside balance checking → avoids repeated work.
*/
    public static void main(String[] args) {

    }
    public boolean isBalanced(TreeNode root) {
        return checkHeight(root) != -1;
    }

    private int checkHeight(TreeNode node) {
        if (node == null) {
            return 0; // height of empty tree is 0
        }

        // Recursively check left subtree
        int leftHeight = checkHeight(node.left);
        if (leftHeight == -1) {
            return -1; // left subtree not balanced
        }

        // Recursively check right subtree
        int rightHeight = checkHeight(node.right);
        if (rightHeight == -1) {
            return -1; // right subtree not balanced
        }

        // If difference in heights > 1, not balanced
        if (Math.abs(leftHeight - rightHeight) > 1) {
            return -1;
        }

        // Otherwise return height of this node
        return 1 + Math.max(leftHeight, rightHeight);
    }
}
