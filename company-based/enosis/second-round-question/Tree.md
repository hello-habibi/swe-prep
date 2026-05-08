# Tree 

- [Tree](#tree)
  - [Binary Tree](#binary-tree)
    - [Tree Representation in C++](#tree-representation-in-c)
    - [Tree Traversing (DFS)](#tree-traversing-dfs)
    - [Tree Traversing (BFS)](#tree-traversing-bfs)
    - [Iterative Preorder](#iterative-preorder)
    - [Iterative Inorder](#iterative-inorder)
    - [Iterative Postorder](#iterative-postorder)


## Binary Tree

### Tree Representation in C++

```c++
struct TreeNode {
    int data;
    TreeNode* left;
    TreeNode* right;

    TreeNode() : data(0), left(nullptr), right(nullptr) {}
    TreeNode(int val) : data(val), left(nullptr), right(nullptr) {}
};
```

**Store Data**:

```c++
TreeNode* root = new TreeNode(10);

root->left = new TreeNode(11);
root->right = new TreeNode(12);
root->left->right = new TreeNode(13);
root->right->left = new TreeNode(14);
```

### Tree Traversing (DFS) 

```c++
void preorder(TreeNode* root) {
    if (!root) return;
    cout << root->data << " ";
    preorder(root->left);
    preorder(root->right);
}

void inorder(TreeNode* root) {
    if (!root) return;
    inorder(root->left);
    cout << root->data << " ";
    inorder(root->right);
}

void postorder(TreeNode* root) {
    if (!root) return;
    postorder(root->left);
    postorder(root->right);
    cout << root->data << " ";
}
```

### Tree Traversing (BFS)

```c++
vector<vector<int>> levelOrder(TreeNode* root) {
    vector<vector<int>> ans;

    if (!root) return ans;

    queue<TreeNode*> q;
    q.push(root);

    while (!q.empty()) {
        int n = q.size();

        vector<int> temp;
        while (n--) {
            TreeNode* node = q.front();
            q.pop();
            temp.push_back(node->data);

            if (node->left) q.push(node->left);
            if (node->right) q.push(node->right);
        }

        ans.push_back(temp);
    }

    return ans;
}
```

### Iterative Preorder

```c++
void iterativePreorder(TreeNode* root) {
    if (!root) return;

    stack<TreeNode*> st;
    st.push(root);

    while (!st.empty()) {
        TreeNode* node = st.top();
        st.pop();

        cout << node->data << " ";

        if (node->right) st.push(node->right);
        if (node->left) st.push(node->left);
    }
}
```

### Iterative Inorder

```c++
void iterativeInorder(TreeNode* root) {
    if (!root) return;

    stack<TreeNode*> st;
    TreeNode* node = root;

    while (true) {
        if (node != nullptr) {
            st.push(node);
            node = node->left;
        } else {
            if (st.empty()) break;
            node = st.top();
            st.pop();

            cout << node->data << " ";
            node = node->right;
        }
    }
}
```

### Iterative Postorder

```c++
void iterativePostorder(TreeNode* root) {
    if (!root) return;

    stack<TreeNode*> st1;
    stack<int> st2;

    st1.push(root);
    while(!st1.empty()) {
        root = st1.top();
        st1.pop();
        st2.push(root->data);

        if (root->left) st1.push(root->left);
        if (root->right) st1.push(root->right);
    }

    while (!st2.empty()) {
        cout << st2.top() << " "; st2.pop();
    } cout << endl;
}
```