import java.util.Collections;

class BPlusTree {
    private BPlusTreeNode root;
    private final int max_node_keys;

    public BPlusTree(int max_node_keys) {
        if (max_node_keys < 3) {
            throw new IllegalArgumentException("Maximum node keys must be at least 3");
        }

        this.root = new BPlusTreeNode(true); // Start with a leaf node as the root
        this.max_node_keys = max_node_keys;
    }

    private BPlusTreeNode findLeaf(int key) {
        BPlusTreeNode node = root;
        while (!node.isLeaf) {
            int i = 0;
            while (i < node.keys.size() && key >= node.keys.get(i)) {
                i++;
            }
            node = node.children.get(i);
        }
        return node;
    }

    // Insert a key into the B+ Tree
    public void insert(int key) {
        BPlusTreeNode leaf = findLeaf(key);
        insertIntoLeafNode(leaf, key);

        // Split the leaf node if it goes past the maximum number of keys
        if (leaf.keys.size() > max_node_keys - 1) {
            splitLeaf(leaf);
        }
    }

    // Insert into the leaf node
    private void insertIntoLeafNode(BPlusTreeNode leaf, int key) {
        int position = Collections.binarySearch(leaf.keys, key);
        if (position < 0) {
            position = -(position + 1);
        }
        leaf.keys.add(position, key);
    }

    // Split a leaf node and update the parent nodes
    private void splitLeaf(BPlusTreeNode leaf) {
        int mid = (max_node_keys + 1) / 2;
        BPlusTreeNode newLeaf = new BPlusTreeNode(true);

        // Move half the keys to the new leaf node
        newLeaf.keys.addAll(leaf.keys.subList(mid, leaf.keys.size()));
        leaf.keys.subList(mid, leaf.keys.size()).clear(); // This will remove the keys from the original leaf

        newLeaf.next = leaf.next;
        leaf.next = newLeaf;

        // If the root splits, create a new root
        if (leaf == root) {
            BPlusTreeNode newRoot = new BPlusTreeNode(false);
            newRoot.keys.add(newLeaf.keys.get(0));
            newRoot.children.add(leaf);
            newRoot.children.add(newLeaf);
            root = newRoot;
        } else {
            insertIntoParentNode(leaf, newLeaf, newLeaf.keys.get(0));
        }
    }

    // Insert into the parent node after a leaf split
    private void insertIntoParentNode(BPlusTreeNode left, BPlusTreeNode right, int key) {
        BPlusTreeNode parent = findParent(root, left);

        if (parent == null) {
            throw new RuntimeException("Parent node not found for insertion");
        }

        int position = Collections.binarySearch(parent.keys, key);
        if (position < 0) {
            position = -(position + 1);
        }

        parent.keys.add(position, key);
        parent.children.add(position + 1, right);

        // Split the internal node if it exceeds the maximum number of keys
        if (parent.keys.size() > max_node_keys - 1) {
            splitInternalNode(parent);
        }
    }

    // Split an internal node
    private void splitInternalNode(BPlusTreeNode internal) {
        int mid = (max_node_keys + 1) / 2;
        BPlusTreeNode newInternal = new BPlusTreeNode(false);

        // Move half of the keys to the new internal node
        newInternal.keys.addAll(internal.keys.subList(mid + 1, internal.keys.size()));
        internal.keys.subList(mid, internal.keys.size()).clear();

        // Move half of the children to the new internal node
        newInternal.children.addAll(internal.children.subList(mid + 1, internal.children.size()));
        internal.children.subList(mid + 1, internal.children.size()).clear();

        // If the root splits, create a new root
        if (internal == root) {
            BPlusTreeNode newRoot = new BPlusTreeNode(false);
            newRoot.keys.add(internal.keys.get(mid));
            newRoot.children.add(internal);
            newRoot.children.add(newInternal);
            root = newRoot;
        } else {
            insertIntoParentNode(internal, newInternal, internal.keys.remove(mid));
        }
    }

    // Find the parent node of a given node
    private BPlusTreeNode findParent(BPlusTreeNode current, BPlusTreeNode target) {
        if (current.isLeaf || current.children.isEmpty()) {
            return null;
        }

        for (int i = 0; i < current.children.size(); i++) {
            BPlusTreeNode child = current.children.get(i);

            if (child == target) {
                return current;
            }

            BPlusTreeNode possibleParent = findParent(child, target);
            if (possibleParent != null) {
                return possibleParent;
            }
        }

        // Parent not found
        return null;
    }

    // Search for a key in the B+ Tree
    public boolean search(int key) {
        BPlusTreeNode node = findLeaf(key);
        int pos = Collections.binarySearch(node.keys, key);
        return pos >= 0;
    }

    // Display the Tree (for debugging purposes)
    public void printTree() {
        printNode(root, 0);
    }

    private void printNode(BPlusTreeNode node, int level) {
        System.out.println("Level " + level + ": " + node.keys);
        if (!node.isLeaf) {
            for (BPlusTreeNode child : node.children) {
                printNode(child, level + 1);
            }
        }
    }

    public static void main(String[] args) {
        BPlusTree tree = new BPlusTree(3);

        // Insert keys into the B+ Tree
        tree.insert(5);
        tree.insert(10);
        tree.insert(25);
        tree.insert(30);
        tree.insert(35);
        tree.insert(40);

        // Print the B+ Tree structure
        System.out.println("Tree after insertion:");
        tree.printTree();

        // Search for keys in the B+ Tree
        System.out.println("Search for 30: " + tree.search(30));
        System.out.println("Search for 40: " + tree.search(45));
    }
}
