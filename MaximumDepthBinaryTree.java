public class MaximumDepthBinaryTree {
    public static void main(String[] args) {

    }
    public int maxDepth(TreeNode root) {
       if(root==null){
           return 0;
       }
       else{
           return checkDepth(root.left,root.right);
       }

    }

    public int checkDepth(TreeNode left,TreeNode right){
        if(left!=null || right!=null){
            return 1+Math.max(
                    checkDepth(left!=null?left.left:null,left!=null?left.right:null),
                    checkDepth(right!=null?right.left:null,right!=null?right.right:null));
        }
        else{
            return 1;
        }
    }


    /*🧩 Algorithm for Maximum Depth of a Binary Tree
Recursive (DFS) Approach
Base Case:

If the root is null, the depth is 0.

Recursive Step:

Recursively compute the maximum depth of the left subtree.

Recursively compute the maximum depth of the right subtree.

Combine Results:

The maximum depth at the current node = 1 + max(leftDepth, rightDepth).

The +1 accounts for the current node itself.

Return:

Return the computed depth.

Iterative (BFS / Level Order Traversal) Approach
Initialize:

Use a queue to perform level-order traversal.

Start by adding the root node to the queue.

Process Levels:

While the queue is not empty:

For each node in the current level, dequeue it and enqueue its children (if any).

After processing all nodes in a level, increment the depth counter.

Return:

When traversal finishes, the depth counter holds the maximum depth.

Complexity
Time Complexity:
𝑂
(
𝑛
)
, where
𝑛
 is the number of nodes (each node is visited once).

Space Complexity:

Recursive DFS:
𝑂
(
ℎ
)
, where
ℎ
 is the height of the tree (stack space).

Iterative BFS:
𝑂
(
𝑛
)
 in the worst case (queue holds all nodes at a level).

So in short:

DFS: "Go down each path, take the longest."

BFS: "Count levels until you run out of nodes."*/
}
