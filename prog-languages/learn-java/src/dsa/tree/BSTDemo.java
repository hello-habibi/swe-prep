package dsa.tree;

import com.sun.source.tree.Tree;

import java.util.ArrayList;
import java.util.List;

public class BSTDemo {
    static class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;

        TreeNode(int val) {
            this.val = val;
            this.left = null;
            this.right = null;
        }
    }

    public static TreeNode insert(TreeNode root, int value) {
        if (root == null) return new TreeNode(value);
        if (root.val > value) {
            root.left = insert(root.left, value);
        } else {
            root.right = insert(root.right, value);
        }
        return root;
    }

    public static TreeNode insert2(TreeNode root, int value) {
        if (root == null) return new TreeNode(value);

        if (root.val > value) {
            root.left = insert2(root.left, value);
        } else {
            root.right = insert2(root.right, value);
        }

        return root;
    }

    public static TreeNode deleteNode(TreeNode root, int value) {
        if (root == null) return null;
        if (root.val > value) {
            root.left = deleteNode(root.left, value);
        } else if (root.val < value) {
            root.right = deleteNode(root.right, value);
        } else {
            // case-I, both left and right are null
            if (root.left == null && root.right == null) {
                return null;
            }

            // case-II, either left is null or right is null
            if (root.left == null) {
                return root.right;
            } else if (root.right == null) {
                return root.left;
            }

            // case-II, both left and right node is not null
            // for this case first find the inorder Successor
            TreeNode IS = findInorderSuccessor(root.right);
            root.val = IS.val;
            root.right = deleteNode(root.right, IS.val);
        }

        return root;
    }

    public static TreeNode findInorderSuccessor(TreeNode root) {
        while (root.left != null) {
            root = root.left;
        }

        return root;
    }

    public static void preOrder(TreeNode root) {
        if (root == null) return;
        System.out.print(root.val + " ");
        preOrder(root.left);
        preOrder(root.right);
    }

    public static boolean searchBST(TreeNode root, int value) {
        if (root == null) return false;

        if (root.val == value) return true;
        else if (root.val > value) {
            return searchBST(root.left, value);
        } else {
            return searchBST(root.right, value);
        }
    }

    public static int findMax(TreeNode root) {
        int mx = Integer.MIN_VALUE;

        if (root == null) return -1;
        while (root != null && root.right != null) {
            root = root.right;
        }

        return root.val;
    }

    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>(List.of(5, 1, 4, 2, 7, 3));
        TreeNode root = null;

        for (int i = 0; i < list.size(); i++) {
            root = insert(root, list.get(i));
        }
        preOrder(root);
        System.out.println();

        System.out.println(searchBST(root, 7));
        System.out.println(searchBST(root, 1));
        System.out.println(searchBST(root, 70));

        deleteNode(root, 342);
        preOrder(root);

        System.out.println();
        System.out.println(findMax(root));
    }
}
