package pracsrc;

public class BST {
    public static class TreeNode {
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

    public static void inorder(TreeNode root) {
        if (root == null) {
            return;
        }

        inorder(root.left);
        System.out.print(root.val + " ");
        inorder(root.right);
    }

    public static int findMax(TreeNode root) {
        if (root == null) return Integer.MIN_VALUE;

        while (root != null && root.right != null) {
            root = root.right;
        }

        return root.val;
    }

    public static boolean searchBST(TreeNode root, int key) {
        if (root == null) return false;

        if (root.val == key) {
            return true;
        } else if (root.val > key) {
            return searchBST(root.left, key);
        } else if (root.val < key) {
            return searchBST(root.right, key);
        }

        return false;
    }

    public static int findMin(TreeNode root) {
        if (root == null) return Integer.MIN_VALUE;

        while (root != null && root.left != null) {
            root = root.left;
        }

        return root.val;
    }


    public static void main(String[] args) {
        TreeNode root = null;

        int[] values = new int[]{5, 3, 2, 7, 1, 8};
        for (int i = 0; i < values.length; i++) {
            root = insert(root, values[i]);
        }
        // inorder traversal
        inorder(root);
        System.out.println();
        System.out.println(findMax(root));
        System.out.println(findMin(root));

        values[1] = 23;

        for (int i = 0; i < values.length; i++) {
            if (searchBST(root, values[i])) {
                System.out.println("Found key: " + values[i]);
            } else {
                System.out.println("Not found");
            }
        }

    }
}
