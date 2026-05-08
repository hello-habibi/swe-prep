package dsa.tree;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class BinaryTreeDemo {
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

    static class BinaryTree {
        static int idx = -1;
        private int maxD = 0;

        TreeNode buildTree(int[] nodes) {
            idx++;
            if (nodes[idx] == -1) return null;

            TreeNode node = new TreeNode(nodes[idx]);
            node.left = buildTree(nodes);
            node.right = buildTree(nodes);

            return node;
        }

        public void preOrder(TreeNode root) {
            if (root == null) return;
            System.out.print(root.val + " ");
            preOrder(root.left);
            preOrder(root.right);
        }

        public List<List<Integer>> levelOrder(TreeNode root) {
            if (root == null) return new ArrayList<>();
            Queue<TreeNode> queue = new LinkedList<>();
            queue.offer(root);

            List<List<Integer>> levelOrderList = new ArrayList<>();
            while (!queue.isEmpty()) {
                int curQueueSize = queue.size();

                List<Integer> list = new ArrayList<>();
                while (curQueueSize-- > 0) {
                    TreeNode node = queue.poll();

                    list.add(node.val);

                    if (node.left != null) queue.offer(node.left);
                    if (node.right != null) queue.offer(node.right);
                }
                levelOrderList.add(list);
            }

            return levelOrderList;
        }

        public int maxDepth(TreeNode root) {
            if (root == null) return 0;
            int left = maxDepth(root.left);
            int right = maxDepth(root.right);

            return 1 + Math.max(left, right);
        }

        public int getDiameter(TreeNode root) {
            if (root == null) return 0;

            int lh = getDiameter(root.left);
            int rh = getDiameter(root.right);

            maxD = Math.max(maxD, lh + rh);

            return 1 + Math.max(lh, rh);
        }
    }

    public static void main(String[] args) {
        int[] nodes = {1, 2, 4, -1, -1, 5, -1, -1, 3, -1, 6, -1, -1};

        BinaryTree tree = new BinaryTree();
        TreeNode btree = tree.buildTree(nodes);
        tree.preOrder(btree);
        System.out.println("\n----level order----");
        List<List<Integer>> out = tree.levelOrder(btree);
        System.out.println(out);
        System.out.println(tree.maxDepth(btree));
        System.out.println(tree.getDiameter(btree));
    }
}
