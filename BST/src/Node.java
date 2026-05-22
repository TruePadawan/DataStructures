public class Node {
    int value;
    Node left, right;

    public Node(int value, Node leftChild, Node rightChild) {
        this.value = value;
        this.left = leftChild;
        this.right = rightChild;
    }
}
