public class ConvertSortedArraytoBinarySearchTree {


    /*🧩 Algorithm: Sorted Array → Height-Balanced BST
Steps
Base Case

If the array is empty, return null (no node).

Find Middle Element

Compute the middle index of the array.

If the array size is even, you can consistently pick either the left middle or right middle to keep results deterministic.

Create Root Node

Make the middle element the root of the current subtree.

Build Left Subtree

Recursively apply the same process to the left half of the array (elements before the middle).

Build Right Subtree

Recursively apply the same process to the right half of the array (elements after the middle).

Return Root

Return the root node, which now has left and right subtrees attached.






🔎 Step-by-Step Example
Array:

Code
nums = [-10, -3, 0, 5, 9]
Find middle → index 2 → element 0.

Root = 0.

Left half = [-10, -3]

Middle = -3 → left child of root.

Left half of that = [-10] → becomes left child of -3.

Right half = [5, 9]

Middle = 5 → right child of root.

Right half of that = [9] → becomes right child of 5.


*/
    public static void main(String[] args) {
        int[] data = {-3,-1,0,2,4};
        System.out.println(sortedArrayToBST(data));
    }
    public static TreeNode sortedArrayToBST(int[] nums) {
        return helper(nums, 0, nums.length - 1);
    }

    private static TreeNode helper(int[] nums, int left, int right) {
        // Base case
        if (left > right) {
            return null;
        }

        // Choose middle element
        int mid = left + (right - left) / 2;  // left middle
        // If you prefer right middle for even size arrays:
        // int mid = left + (right - left + 1) / 2;

        // Create root node
        TreeNode root = new TreeNode(nums[mid]);

        // Recursively build left and right subtrees
        root.left = helper(nums, left, mid - 1);
        root.right = helper(nums, mid + 1, right);

        return root;
    }


}
