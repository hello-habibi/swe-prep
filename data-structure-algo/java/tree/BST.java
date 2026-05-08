package Tree;

import java.util.ArrayList;
import java.util.List;

public class BST {
    static class Node {
        int data;
        Node left;
        Node right;

        Node(int data) {
            this.data = data;
            this.left = null;
            this.right = null;
        }
    }

    public static Node insert(Node root, int value) {
        if (root == null) {
            return new Node(value);
        }

        if (root.data > value) {
            root.left = insert(root.left, value);
        } else {
            root.right  = insert(root.right, value);
        }

        return root;
    }

    public static void inorder(Node root) {
        if (root == null) return;
        inorder(root.left);
        System.out.print(root.data + " ");
        inorder(root.right);
    }

    public static boolean searchBST(Node root, int key) {
        if (root == null) return false;

        if (root.data == key) return true;
        else if (root.data > key) {
            return searchBST(root.left, key);
        } else {
            return searchBST(root.right, key);
        }
    }

    public static Node deleteNodeBST(Node root, int key) {
        if (root == null) return null;
        if (key < root.data) {
            root.left = deleteNodeBST(root.left, key);
        } else if (key > root.data) {
            root.right = deleteNodeBST(root.right, key);
        } else {
            // delete case
            // case 1
            if (root.left == null && root.right == null) {
                return null;
            }

            // case 2
            if (root.left == null) {
                return root.right;
            } else if (root.right == null) {
                return root.left;
            }

            Node IS = inorderSuccessor(root.right);
            root.data = IS.data;
            root.right = deleteNodeBST(root.right, IS.data);
        }

        return root;
    }
    public static Node inorderSuccessor(Node root) {
        while (root.left != null) {
            root = root.left;
        }

        return root;
    }

    public static void printRange(Node root, int x, int y) {
        if (root == null) return;
        if (root.data >= x && root.data <= y) {
            printRange(root.left, x, y);
            System.out.print(root.data + " ");
            printRange(root.right, x, y);
        } else if (root.data >= y) {
            printRange(root.left, x, y);
        } else {
            printRange(root.right, x, y);
        }
    }

    public static void printRoot2Leaf(Node root, ArrayList<Integer> path) {
        if (root == null) return;
        path.add(root.data);
        if (root.left == null && root.right == null) System.out.println(path);
        else {
            printRoot2Leaf(root.left, path);
            printRoot2Leaf(root.right, path);
        }
        path.remove(path.size() - 1); // remove last element;
    }

    public static void main(String[] args) {
//        int[] values = {5,1,3,4,2,7};
        ArrayList<Integer> values = new ArrayList<>(List.of(5,1,3,4,2,7));
        Node root = null;

        for (int i = 0; i < values.size(); i++) {
            root = insert(root, values.get(i));
        }

        inorder(root);

//        values.add(10);
//        for (int i = 0; i < values.size(); i++) {
//            System.out.println(searchBST(root, values.get(i)));
//        }

//        root = deleteNodeBST(root, 5);

//        inorder(root);
        System.out.println();
        printRange(root, 7, 15);
        System.out.println();
        inorder(root);
        System.out.println();
        printRoot2Leaf(root, new ArrayList<>());
    }
}