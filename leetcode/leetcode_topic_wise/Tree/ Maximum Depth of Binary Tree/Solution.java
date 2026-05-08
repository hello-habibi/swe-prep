class TreeNode {
    int val;
    TreeNode left;
    TreeNode right;

    TreeNode() {
    }

    TreeNode(int val) {
        this.val = val;
    }

    TreeNode(int val, TreeNode left, TreeNode right) {
        this.val = val;
        this.left = left;
        this.right = right;
    }
}

public class Solution {
    int dfs(TreeNode root) {
        if (root == null)
            return 0;

        int l = dfs(root.left);
        int r = dfs(root.right);

        return 1 + Math.max(l, r);
    }

    public int maxDepth(TreeNode root) {
        if (root == null)
            return 0;

        return dfs(root);
    }
}