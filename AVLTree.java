public class AVLTree<K extends Comparable<K>, V> extends BinarySearchTree<K, V> {

    public AVLTree() {
        super();
    }

    // Inserts the key-value pair, updating the value if the key already exists.
    // Returns the previous value for the key, or null if the key is new.
    public V insert(K key, V value) {
        V answer = find(key);
        if (answer == null) {
            size++;
        }
        root = insert(key, value, root);
        return answer;
    }

    // Inserts into the subtree rooted at curr and returns the new root of that subtree.
    private TreeNode<K, V> insert(K key, V value, TreeNode<K, V> curr) {
        if (curr == null) {
            return new TreeNode<>(key, value);
        }
        int cmp = curr.key.compareTo(key);
        if (cmp == 0) {
            curr.value = value;
        } else if (cmp < 0) {
            curr.right = insert(key, value, curr.right);
        } else {
            curr.left = insert(key, value, curr.left);
        }
        curr.updateHeight();
        return rebalance(curr, key);
    }

    // If curr is unbalanced, performs the necessary rotation and returns the new root.
    // Returns curr unchanged if already balanced.
    private TreeNode<K, V> rebalance(TreeNode<K, V> curr, K key) {
        int balance = getBalance(curr);
        if (balance > 1 && key.compareTo(curr.left.key) < 0) {
            return rotateRight(curr);
        }
        if (balance > 1 && key.compareTo(curr.left.key) > 0) {
            curr.left = rotateLeft(curr.left);
            return rotateRight(curr);
        }
        if (balance < -1 && key.compareTo(curr.right.key) > 0) {
            return rotateLeft(curr);
        }
        if (balance < -1 && key.compareTo(curr.right.key) < 0) {
            curr.right = rotateRight(curr.right);
            return rotateLeft(curr);
        }
        return curr;
    }

    // Returns left subtree height minus right subtree height for the given node.
    private int getBalance(TreeNode<K, V> node) {
        int leftHeight = node.left == null ? -1 : node.left.height;
        int rightHeight = node.right == null ? -1 : node.right.height;
        return leftHeight - rightHeight;
    }

    // Rotates right at y, making y's left child the new root of this subtree.
    private TreeNode<K, V> rotateRight(TreeNode<K, V> y) {
        TreeNode<K, V> x = y.left;
        y.left = x.right;
        x.right = y;
        y.updateHeight();
        x.updateHeight();
        return x;
    }

    // Rotates left at x, making x's right child the new root of this subtree.
    private TreeNode<K, V> rotateLeft(TreeNode<K, V> x) {
        TreeNode<K, V> y = x.right;
        x.right = y.left;
        y.left = x;
        x.updateHeight();
        y.updateHeight();
        return y;
    }
}
