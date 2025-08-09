
public class AVLTREETEST {
    public static void main(String args[]) {
        AVLTREE tree = new AVLTREE();
        
        System.out.println("=== INSERTION TESTING ===");
        int[] insertSequence = {50, 25, 75, 10, 30, 60, 80, 5, 15, 28, 35, 55, 65, 78, 85, 
                               1, 8, 12, 18, 26, 29, 32, 40, 52, 58, 62, 70, 76, 79, 82, 90};
        
        for (int key : insertSequence) {
            System.out.println("\nInserting " + key);
            tree.insert(key);
            tree.printTree();
        }
        
        System.out.println("\n=== SEARCH TESTING ===");
        // Search for min and max
        System.out.println("Minimum element: " + tree.getMin());
        System.out.println("Maximum element: " + tree.getMax());
        
        // Search for existing elements
        tree.search(50);
        tree.search(25);
        tree.search(75);
        tree.search(10);
        tree.search(30);
        
        // Search for non-existent elements
        tree.search(2);
        tree.search(20);
        tree.search(45);
        tree.search(63);
        tree.search(95);
        
        System.out.println("\n=== DELETION TESTING ===");
        // Delete 1 and search
        System.out.println("\nDeleting 1");
        tree.delete(1);
        tree.printTree();
        tree.search(1);
        tree.search(5);
        tree.search(8);
        
        // Delete 8 and search
        System.out.println("\nDeleting 8");
        tree.delete(8);
        tree.printTree();
        tree.search(8);
        
        // Delete 25 and search
        System.out.println("\nDeleting 25");
        tree.delete(25);
        tree.printTree();
        tree.search(25);
        
        // Delete 50 and search
        System.out.println("\nDeleting 50");
        tree.delete(50);
        tree.printTree();
        tree.search(50);
        
        // Delete 15 and observe RR imbalance
        System.out.println("\nDeleting 15");
        tree.delete(15);
        tree.printTree();
        
        // Delete 85 and observe LL imbalance
        System.out.println("\nDeleting 85");
        tree.delete(85);
        tree.printTree();
        
        // Delete 75 and observe LR imbalance
        System.out.println("\nDeleting 75");
        tree.delete(75);
        tree.printTree();
        
        // Delete 30 and observe RL imbalance
        System.out.println("\nDeleting 30");
        tree.delete(30);
        tree.printTree();
        
        // Continue with remaining deletions
        int[] deleteSequence = {60, 40, 70, 90};
        for (int key : deleteSequence) {
            System.out.println("\nDeleting " + key);
            tree.delete(key);
            tree.printTree();
        }
        
        System.out.println("\n=== RE-INSERTION TESTING ===");
        // Re-insert previously deleted elements
        tree.insert(1);
        tree.printTree();
        tree.insert(25);
        tree.printTree();
        tree.insert(50);
        tree.printTree();
        
        System.out.println("\nFinal tree structure:");
        tree.printTree();
        System.out.println("In-order traversal:");
        tree.inOrder();
    }
}
