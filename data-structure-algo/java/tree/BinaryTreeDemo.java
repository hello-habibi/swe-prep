package Tree;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class BinaryTreeDemo {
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

    static class BinaryTree {
        static int idx = -1;
        private int maxDiameter = 0;
        
        public Node buildTree(int[] nodes) {
            idx++;
            if (nodes[idx] == -1) return null;

            Node node = new Node(nodes[idx]);
            node.left = buildTree(nodes);
            node.right = buildTree(nodes);

            return node;
        }

        public void preorder(Node root) {
            if (root == null) return;
            System.out.print(root.data + " ");
            preorder(root.left);
            preorder(root.right);
        }

        public void inorder(Node root) {
            if (root == null) return;
            inorder(root.left);
            System.out.print(root.data + " ");
            inorder(root.right);
        }

        public void postorder(Node root) {
            if (root == null) return;
            postorder(root.left);
            postorder(root.right);
            System.out.print(root.data + " ");
        }

        public List<List<Integer>> levelOrder(Node root) {
            List<List<Integer>> list = new ArrayList<>();
            Queue<Node> q = new LinkedList<>();

            q.add(root);
            while (!q.isEmpty()) {
                int size = q.size();

                List<Integer> temp = new ArrayList<>();
                for (int i = 0; i < size; i++) {
                    Node node = q.poll();
                    temp.add(node.data);
                    if (node.left != null) q.add(node.left);
                    if (node.right != null) q.add(node.right);
                }
                list.add(temp);
            }

            return list;
        }

        public int countNode(Node root) {
            if (root == null) {
                return 0;
            }
            int l = countNode(root.left);
            int r = countNode(root.right);

            return 1 + l + r;
        }

        public int maxDepth(Node root) {
            if (root == null) return 0;
            int l = maxDepth(root.left);
            int r = maxDepth(root.right);

            return 1 + Math.max(l, r);
        }

        public int sumOfNodes(Node root) {
            if (root == null) return 0;
            int leftSum = sumOfNodes(root.left);
            int rightSum = sumOfNodes(root.right);

            return leftSum + rightSum + root.data;
        }

        private int calculateHeight(Node root) {
            if (root == null) return 0;

            int left = calculateHeight(root.left);
            int right = calculateHeight(root.right);

            maxDiameter = Math.max(maxDiameter, left + right);

            return 1 + Math.max(left, right);
        }
        public int getMaxDiameter(Node root) {
            calculateHeight(root);
            return maxDiameter;
        }
    }

    public static void main(String[] args) {
        // given preorder
        int[] nodes = {1, 2, 4, -1, -1, 5, -1, -1, 3, -1, 6, -1, -1};
        // int[] dummy = {1,2,3,-1,-1,-1,4,-1,-1};

        // build tree
        BinaryTree tree = new BinaryTree();
        Node root = tree.buildTree(nodes);
        // basic traverse
        tree.preorder(root);
        System.out.println();
        tree.inorder(root);
        System.out.println();
        tree.postorder(root);
        System.out.println();
        //level order traverse
        List<List<Integer>> list = tree.levelOrder(root);
        System.out.println(list);

        System.out.println(tree.countNode(root));
        System.out.println(tree.maxDepth(root));
        System.out.println(tree.sumOfNodes(root));
        System.out.println(tree.getMaxDiameter(root));
    }
}