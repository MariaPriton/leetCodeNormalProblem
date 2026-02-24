import javax.swing.tree.DefaultMutableTreeNode;

// Custom Tree Node for a Binary Tree
class SingleTreeNode {
    int data;
    SingleTreeNode left;
    SingleTreeNode right;

    // Constructor
    public SingleTreeNode(int data) {
        this.data = data;
        this.left = null;
        this.right = null;
    }
}

// Demo usage
public class SingleTreeNodeSample {
    public static void main(String[] args) {
        // Create nodes
//        User Defined
        SingleTreeNode root = new SingleTreeNode(10);
        root.left = new SingleTreeNode(5);
        root.right = new SingleTreeNode(20);

        // Print structure
        System.out.println("Root: " + root.data);
        System.out.println("Left Child: " + root.left.data);
        System.out.println("Right Child: " + root.right.data);


//        Inbuild Class
        // Create root node
        DefaultMutableTreeNode root1 = new DefaultMutableTreeNode("Root");

        // Add children
        DefaultMutableTreeNode child1 = new DefaultMutableTreeNode("Child 1");
        DefaultMutableTreeNode child2 = new DefaultMutableTreeNode("Child 2");

        root1.add(child1);
        root1.add(child2);

        // Add grandchild
        DefaultMutableTreeNode grandChild = new DefaultMutableTreeNode("GrandChild of Child 1");
        child1.add(grandChild);

        // Print structure
        System.out.println("Root: " + root);
        System.out.println("Children of Root: " + root1.children());

        /*That’s a sharp observation 👌. The key thing to understand is that DefaultMutableTreeNode (from javax.swing.tree) is not a binary tree node. It’s designed for GUI trees (JTree), which are general-purpose hierarchical structures.

🔑 Difference from Binary Tree
In a binary tree, each node explicitly has left and right references.

In DefaultMutableTreeNode, children are stored in a list (Vector).

The first child is at index 0, the second at index 1, and so on.

There is no concept of left or right — just an ordered list of children.*/
    }
}
