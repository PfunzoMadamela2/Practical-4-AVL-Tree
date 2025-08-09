
class AVLNode {
    int key;
    int height;
    AVLNode left, right;

    AVLNode(int key) {
        this.key = key;
        this.height = 1;
    }
}

public class AVLTREE {
    private AVLNode root;
    private int searchComparisons;

    // getting the height of tree
    private int height(AVLNode node) {
        if (node == null) return 0;
        return node.height;
    }

    // to ensure we get the balance factor of node
    private int getBalance(AVLNode node) {
        if (node == null) return 0;
        return height(node.left) - height(node.right);
    }

    // Right rotate subtree rooted with y
    private AVLNode rightRotate(AVLNode y) {
        System.out.println("Performing RR rotation at node: " + y.key);
        AVLNode x = y.left;
        AVLNode T2 = x.right;

        // to perform rotation
        x.right = y;
        y.left = T2;

        // this updates the height of the tree 
        y.height = Math.max(height(y.left), height(y.right)) + 1;
        x.height = Math.max(height(x.left), height(x.right)) + 1;

        return x;
    }

    // Left rotate subtree rooted with x
    private AVLNode leftRotate(AVLNode x) {
        System.out.println("Performing LL rotation at node: " + x.key);
        AVLNode y = x.right;
        AVLNode T2 = y.left;

        // to perform rotation
        y.left = x;
        x.right = T2;

        // it updates the height of the tree
        x.height = Math.max(height(x.left), height(x.right)) + 1;
        y.height = Math.max(height(y.left), height(y.right)) + 1;

        return y;
    }

    // Insert a key into the AVL tree
    public void insert(int key) {
        long startTime = System.nanoTime();
        root = insert(root, key);
        long endTime = System.nanoTime();
        System.out.println("Insertion of " + key + " took " + (endTime - startTime) + " ns");
    }

    private AVLNode insert(AVLNode node, int key) {
        // Perform normal BST insertion
        if (node == null) return new AVLNode(key);

        if (key < node.key) {
            node.left = insert(node.left, key);
        } else if (key > node.key) {
            node.right = insert(node.right, key);
        } else {
            return node; // Duplicate keys not allowed
        }

        // Update height of this ancestor node
        node.height = 1 + Math.max(height(node.left), height(node.right));

        // Get the balance factor to check if unbalanced
        int balance = getBalance(node);

        // If unbalanced, perform appropriate rotations
        // Left Left Case
        if (balance > 1 && key < node.left.key) {
            return rightRotate(node);
        }

        // Right Right Case
        if (balance < -1 && key > node.right.key) {
            return leftRotate(node);
        }

        // Left Right Case
        if (balance > 1 && key > node.left.key) {
            System.out.println("Performing LR rotation at node: " + node.key);
            node.left = leftRotate(node.left);
            return rightRotate(node);
        }

        // Right Left Case
        if (balance < -1 && key < node.right.key) {
            System.out.println("Performing RL rotation at node: " + node.key);
            node.right = rightRotate(node.right);
            return leftRotate(node);
        }

        return node;
    }

    // Delete a key from the AVL tree
    public void delete(int key) {
        long startTime = System.nanoTime();
        root = delete(root, key);
        long endTime = System.nanoTime();
        System.out.println("Deletion of " + key + " took " + (endTime - startTime) + " ns");
    }

    private AVLNode delete(AVLNode root, int key) {
        // Perform standard BST delete
        if (root == null) return root;

        if (key < root.key) {
            root.left = delete(root.left, key);
        } else if (key > root.key) {
            root.right = delete(root.right, key);
        } else {
            // Node with only one child or no child
            if ((root.left == null) || (root.right == null)) {
                AVLNode temp = null;
                if (temp == root.left) {
                    temp = root.right;
                } else {
                    temp = root.left;
                }

                // No child case
                if (temp == null) {
                    temp = root;
                    root = null;
                } else { // One child case
                    root = temp; // Copy the contents of the non-empty child
                }
            } else {
                // Node with two children: Get inorder successor
                AVLNode temp = minValueNode(root.right);

                // Copy the inorder successor's data to this node
                root.key = temp.key;

                // Delete the inorder successor
                root.right = delete(root.right, temp.key);
            }
        }

        // If the tree had only one node then return
        if (root == null) return root;

        // Update height of the current node
        root.height = Math.max(height(root.left), height(root.right)) + 1;

        // Get the balance factor to check if unbalanced
        int balance = getBalance(root);

        // If unbalanced, perform appropriate rotations
        // Left Left Case
        if (balance > 1 && getBalance(root.left) >= 0) {
            return rightRotate(root);
        }

        // Left Right Case
        if (balance > 1 && getBalance(root.left) < 0) {
            System.out.println("Performing LR rotation at node: " + root.key);
            root.left = leftRotate(root.left);
            return rightRotate(root);
        }

        // Right Right Case
        if (balance < -1 && getBalance(root.right) <= 0) {
            return leftRotate(root);
        }

        // Right Left Case
        if (balance < -1 && getBalance(root.right) > 0) {
            System.out.println("Performing RL rotation at node: " + root.key);
            root.right = rightRotate(root.right);
            return leftRotate(root);
        }

        return root;
    }

    // Search for a key in the AVL tree
    public boolean search(int key) {
        searchComparisons = 0;
        long startTime = System.nanoTime();
        boolean result = search(root, key);
        long endTime = System.nanoTime();
        System.out.println("Searching for " + key + " took " + (endTime - startTime) + 
                         " ns. Found: " + result + ". Comparisons: " + searchComparisons);
        return result;
    }

    private boolean search(AVLNode node, int key) {
        if (node == null) {
            searchComparisons++;
            return false;
        }
        
        searchComparisons++;
        if (key == node.key) {
            return true;
        }
        
        searchComparisons++;
        if (key < node.key) {
            return search(node.left, key);
        } else {
            return search(node.right, key);
        }
    }

    // Get minimum value node
    public int getMin() {
        AVLNode current = root;
        while (current.left != null) {
            current = current.left;
        }
        return current.key;
    }

    // Get maximum value node
    public int getMax() {
        AVLNode current = root;
        while (current.right != null) {
            current = current.right;
        }
        return current.key;
    }

    private AVLNode minValueNode(AVLNode node) {
        AVLNode current = node;
        while (current.left != null) {
            current = current.left;
        }
        return current;
    }

    // Print the tree in-order
    public void inOrder() {
        inOrder(root);
        System.out.println();
    }

    private void inOrder(AVLNode node) {
        if (node != null) {
            inOrder(node.left);
            System.out.print(node.key + " ");
            inOrder(node.right);
        }
    }

    // Print the tree structure
    public void printTree() {
        System.out.println("Current AVL Tree Structure:");
        printTree(root, "", true);
    }

    private void printTree(AVLNode node, String indent, boolean last) {
        if (node != null) {
            System.out.print(indent);
            if (last) {
                System.out.print("Right----");
                indent += "     ";
            } else {
                System.out.print("Left----");
                indent += "|    ";
            }
            System.out.println(node.key + "(height :" + node.height + ")");
            printTree(node.left, indent, false);
            printTree(node.right, indent, true);
        }
    }

   
}