import com.sun.source.tree.Tree;

import java.util.LinkedList;
import java.util.Queue;

public class MinimumDepthBinaryTree {


    /*🌳 Problem Reminder
We want the minimum depth:

Depth = number of nodes from root down to a leaf.

A leaf = node with no children.

Minimum depth = shortest path from root to any leaf.

🧩 Algorithm (Breadth-First Search)
Step 1: Handle empty tree
If the root is null, return 0. (No nodes → depth is 0.)

Step 2: Initialize BFS
Create a queue to hold nodes.

Start by adding the root node to the queue.

Keep a variable depth = 1 (root is at depth 1).

Step 3: Process level by level
While the queue is not empty:

Get the number of nodes at the current level (size = queue.size()).

For each node in this level:

Remove the node from the queue.

Check if it’s a leaf (both left and right children are null).

If yes → return the current depth. (Because BFS guarantees this is the first leaf we encounter, so it’s the minimum depth.)

If not a leaf:

Add its non-null children to the queue.

After finishing this level, increase depth by 1.

Step 4: Return result
The algorithm will stop as soon as it finds the first leaf.

That depth is the minimum depth.

✅ Example Walkthrough
Tree:

Code
        1
       / \
      2   3
     /
    4
Start: queue = [1], depth = 1.

Level 1: node 1 → not a leaf → enqueue 2 and 3.

Level 2: nodes 2 and 3.

Node 2 → not a leaf → enqueue 4.

Node 3 → leaf → return depth = 2.

Answer = 2.

🔎 Why BFS Works Best Here
BFS explores level by level.

The first leaf found is guaranteed to be the closest to the root.

No need to explore deeper paths once a leaf is found.

Time complexity: O(n) in worst case (visit all nodes).

Space complexity: O(w), where w = max width of the tree.*/
    public static void main(String[] args) {

    }

    public int minDepth(TreeNode root) {
        if (root == null) return 0;

        Queue<TreeNode> queue = new LinkedList<>();
        queue.offer(root);
        int depth = 1;

        while (!queue.isEmpty()) {
            int size = queue.size();
            for (int i = 0; i < size; i++) {
                TreeNode node = queue.poll();

                // If it's a leaf, return current depth
                if (node.left == null && node.right == null) {
                    return depth;
                }

                // Add children to queue
                if (node.left != null) queue.offer(node.left);
                if (node.right != null) queue.offer(node.right);
            }
            depth++;
        }
        return depth;

    }


}
