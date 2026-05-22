import java.util.Arrays;
import java.util.List;

public class BST {
    Node root;

    // Recursive function to insert a new node
    Node insertRecursive(Node root, int value) {
        if (root == null) {
            root = new Node(value, null, null);
            return root;
        }
        if (value < root.value)
            root.left = insertRecursive(root.left, value);
        else if (value > root.value)
            root.right = insertRecursive(root.right, value);

        return root;
    }

    void insert(int key) {
        root = insertRecursive(root, key);
    }

    void buildFromList(List<Integer> values) {
        for (int value : values) {
            insert(value);
        }
    }

    void inorder() {
        inorderRecursive(root);
        System.out.println();
    }

    void inorderRecursive(Node root) {
        if (root != null) {
            inorderRecursive(root.left);
            System.out.print(root.value + " ");
            inorderRecursive(root.right);
        }
    }

    void preorder() {
        preorderRecursive(root);
        System.out.println();
    }

    void preorderRecursive(Node root) {
        if (root != null) {
            System.out.print(root.value + " ");
            preorderRecursive(root.left);
            preorderRecursive(root.right);
        }
    }

    void postorder() {
        postorderRecursive(root);
        System.out.println();
    }

    void postorderRecursive(Node root) {
        if (root != null) {
            postorderRecursive(root.left);
            postorderRecursive(root.right);
            System.out.print(root.value + " ");
        }
    }

    public static void main(String[] args) {
        BST tree = new BST();

        // Create a list of values
        List<Integer> values = Arrays.asList(50, 30, 20, 40, 70, 60, 80);
        System.out.println("Building BST from list: " + values);

        // Build the tree
        tree.buildFromList(values);

        // Test traversals
        System.out.println("\nPre-order traversal (Root, Left, Right):");
        tree.preorder();

        System.out.println("\nIn-order traversal (Left, Root, Right) - Should be sorted:");
        tree.inorder();

        System.out.println("\nPost-order traversal (Left, Right, Root):");
        tree.postorder();
    }
}