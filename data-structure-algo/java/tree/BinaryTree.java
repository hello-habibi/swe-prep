public class BinaryTree {
    static class Node {
        int data;
        Node left;
        Node right;

        Node(int val) {
            data = val;
            left = null;
            right = null;
        }
    }

    static class BTree {
        static int idx = -1;

        Node buildTree(int[] nodes) {
            idx++;

            if (nodes[idx] == -1) return null;

            Node node = new Node(nodes[idx]);
            node.left = buildTree(nodes);
            node.right = buildTree(nodes)
        
            return node;
        }

        public void preorder(Node root) {
            if (root = null) return;

            System.out.print(root.data + " ");
            preorder
        }
    }

    public static void main(String[] args) {
        int[] nodes = {1, 2, 4, -1, -1, 5, -1, -1, 3, -1, 6, -1, -1};

    }
}