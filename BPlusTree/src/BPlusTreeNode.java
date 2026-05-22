import java.util.ArrayList;
import java.util.List;

// B+ Tree Node class to represent internal and leaf nodes
public class BPlusTreeNode {
    boolean isLeaf;

    List<Integer> keys;

    // Children nodes (for the internal nodes)
    List<BPlusTreeNode> children;

    // Links to the next leaf node 
    BPlusTreeNode next;

    public BPlusTreeNode(boolean isLeaf) {
        this.isLeaf = isLeaf;
        this.keys = new ArrayList<>();
        this.children = new ArrayList<>();
        this.next = null;
    }
}