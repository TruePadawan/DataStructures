public class Node {
    int key;
    int height;
    Node left, right;

    public Node(int key) {
        this.key = key;
        this.height = 1; // New node is initially added at leaf
    }
}