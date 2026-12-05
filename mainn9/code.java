package record;

import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

class BinaryTree<T> {

    class Node {
        T data;
        Node left, right;

        Node(T data) {
            this.data = data;
        }
    }

    Node root;

    Node createNode(T data) {
        return new Node(data);
    }

    void preorder(Node node) {
        if (node == null)
            return;
        System.out.print(node.data + " ");
        preorder(node.left);
        preorder(node.right);
    }

    void inorder(Node node) {
        if (node == null)
            return;
        inorder(node.left);
        System.out.print(node.data + " ");
        inorder(node.right);
    }

    void postorder(Node node) {
        if (node == null)
            return;
        postorder(node.left);
        postorder(node.right);
        System.out.print(node.data + " ");
    }

    void levelOrder(Node node) {
        if (node == null)
            return;

        Queue<Node> queue = new LinkedList<Node>();
        queue.add(node);

        while (!queue.isEmpty()) {
            Node current = queue.remove();
            System.out.print(current.data + " ");

            if (current.left != null)
                queue.add(current.left);

            if (current.right != null)
                queue.add(current.right);
        }
    }

    void displayAll() {
        if (root == null) {
            System.out.println("Tree is empty");
            return;
        }

        System.out.print("Preorder = ");
        preorder(root);
        System.out.println();

        System.out.print("Inorder = ");
        inorder(root);
        System.out.println();

        System.out.print("Postorder = ");
        postorder(root);
        System.out.println();

        System.out.print("Level Order = ");
        levelOrder(root);
        System.out.println();
    }
}

public class main9 {

    static void printDetails() {
        System.out.println("==========================");
        System.out.println("NAME:VARSHA.S.S");
        System.out.println("REG.NO:2117250020494");
        System.out.println("==========================");
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("BINARY TREE TEST CASES");
        System.out.println("1. Normal Tree");
        System.out.println("2. Breadth-First Search");
        System.out.println("3. Multi-Level Tree");
        System.out.println("4. Single Node Tree");
        System.out.println("5. Left-Skewed Tree");
        System.out.println("6. Right-Skewed Tree");
        System.out.println("7. Empty Tree");
        System.out.println("8. String Tree");
        System.out.println("9. Character Tree");
        System.out.println("10. Full 7-Node Tree");
        System.out.print("Enter test case number: ");

        int choice = sc.nextInt();

        if (choice == 1) {
            BinaryTree<Integer> tree = new BinaryTree<Integer>();
            tree.root = tree.createNode(10);
            tree.root.left = tree.createNode(5);
            tree.root.right = tree.createNode(20);

            System.out.println("Normal Tree");
            System.out.print("Preorder = ");
            tree.preorder(tree.root);
            System.out.println();
            printDetails();
        }

        else if (choice == 2) {
            BinaryTree<Integer> tree = new BinaryTree<Integer>();
            tree.root = tree.createNode(10);
            tree.root.left = tree.createNode(5);
            tree.root.right = tree.createNode(20);

            System.out.println("Breadth-First Search");
            System.out.print("Level Order = ");
            tree.levelOrder(tree.root);
            System.out.println();
            printDetails();
        }

        else if (choice == 3) {
            BinaryTree<Integer> tree = new BinaryTree<Integer>();
            tree.root = tree.createNode(10);
            tree.root.left = tree.createNode(5);
            tree.root.right = tree.createNode(20);
            tree.root.left.left = tree.createNode(2);
            tree.root.left.right = tree.createNode(8);

            System.out.println("Multi-Level Tree");
            tree.displayAll();
            printDetails();
        }

        else if (choice == 4) {
            BinaryTree<Integer> tree = new BinaryTree<Integer>();
            tree.root = tree.createNode(100);

            System.out.println("Single Node Tree");
            tree.displayAll();
            printDetails();
        }

        else if (choice == 5) {
            BinaryTree<Integer> tree = new BinaryTree<Integer>();
            tree.root = tree.createNode(30);
            tree.root.left = tree.createNode(20);
            tree.root.left.left = tree.createNode(10);

            System.out.println("Left-Skewed Tree");
            tree.displayAll();
            printDetails();
        }

        else if (choice == 6) {
            BinaryTree<Integer> tree = new BinaryTree<Integer>();
            tree.root = tree.createNode(10);
            tree.root.right = tree.createNode(20);
            tree.root.right.right = tree.createNode(30);

            System.out.println("Right-Skewed Tree");
            tree.displayAll();
            printDetails();
        }

        else if (choice == 7) {
            BinaryTree<Integer> tree = new BinaryTree<Integer>();

            System.out.println("Empty Tree");
            tree.displayAll();
            printDetails();
        }

        else if (choice == 8) {
            BinaryTree<String> tree = new BinaryTree<String>();
            tree.root = tree.createNode("M");
            tree.root.left = tree.createNode("B");
            tree.root.right = tree.createNode("X");

            System.out.println("String Tree");
            tree.displayAll();
            printDetails();
        }

        else if (choice == 9) {
            BinaryTree<Character> tree = new BinaryTree<Character>();
            tree.root = tree.createNode('D');
            tree.root.left = tree.createNode('B');
            tree.root.right = tree.createNode('F');

            System.out.println("Character Tree");
            tree.displayAll();
            printDetails();
        }

        else if (choice == 10) {
            BinaryTree<Integer> tree = new BinaryTree<Integer>();
            tree.root = tree.createNode(1);
            tree.root.left = tree.createNode(2);
            tree.root.right = tree.createNode(3);
            tree.root.left.left = tree.createNode(4);
            tree.root.left.right = tree.createNode(5);
            tree.root.right.left = tree.createNode(6);
            tree.root.right.right = tree.createNode(7);

            System.out.println("Full 7-Node Tree");
            tree.displayAll();
            printDetails();
        }

        else {
            System.out.println("Invalid test case number");
            printDetails();
        }

        sc.close();
    }
}

