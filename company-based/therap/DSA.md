### Linked List Cycle - I [Leetcode](https://leetcode.com/problems/linked-list-cycle/description/)

```java
/**
 * Definition for singly-linked list.
 * class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode(int x) {
 *         val = x;
 *         next = null;
 *     }
 * }
 */
public class Solution {
    public boolean hasCycle(ListNode head) {
        Map<ListNode, Boolean> mp = new HashMap<>();

        ListNode dummy = head;

        while (dummy != null) {
            if (mp.containsKey(dummy)) {
                return true;
            }
            mp.put(dummy, true);
            dummy = dummy.next;
        }

        return false;
    }
}


/**
 * Definition for singly-linked list.
 * class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode(int x) {
 *         val = x;
 *         next = null;
 *     }
 * }
 */
public class Solution {
    public boolean hasCycle(ListNode head) {
        ListNode fast = head;
        ListNode slow = head;

        while (fast != null && fast.next != null) {
            fast = fast.next.next;
            slow = slow.next;

            if (fast == slow) {
                return true;
            }
        }

        return false;
    }
}
```


### Linked List Reverse [Leetcode](https://leetcode.com/problems/reverse-linked-list/description/)

```java
/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
class Solution {
    public ListNode reverseList(ListNode head) {
        ListNode prev = null;
        ListNode curr = head;
        ListNode next = null;

        while (curr != null) {
            next = curr.next;
            curr.next = prev;

            prev = curr;
            curr = next;   
        }

        return prev;
    }
}
```

### Palindrome Linked List [Leetcode](https://leetcode.com/problems/palindrome-linked-list/description/)

```java
/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
class Solution {
    public boolean isPalindrome(ListNode head) {
        if (head == null || head.next == null) return true;
        
        int totalNodes = 0;
        ListNode dummy = head;

        while (dummy != null) {
            dummy = dummy.next;
            totalNodes++;
        }

        boolean isOdd = totalNodes % 2 == 0 ? false : true;
        totalNodes /= 2;


        ListNode prev = null;
        ListNode curr = head;
        ListNode next = null;

        while (totalNodes > 0) {
            next = curr.next;
            curr.next = prev;

            prev = curr;
            curr = next;
            totalNodes--;
        }

        dummy = isOdd == true ? curr.next : curr;

        while (dummy != null) {
            if (dummy.val != prev.val) {
                return false;
            }

            dummy = dummy.next;
            prev = prev.next;
        }


        return true;
    }
}
```

### Linked List Cycle II [Leetcode](https://leetcode.com/problems/linked-list-cycle-ii/)

```java
/**
 * Definition for singly-linked list.
 * class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode(int x) {
 *         val = x;
 *         next = null;
 *     }
 * }
 */
public class Solution {
    public ListNode detectCycle(ListNode head) {
        ListNode fast = head;
        ListNode slow = head;

        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;

            if (slow == fast) {
                slow = head;

                while (slow != fast) {
                    fast = fast.next;
                    slow = slow.next;
                }

                return slow;
            }
        }

        return null;
    }
}


/**
 * Definition for singly-linked list.
 * class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode(int x) {
 *         val = x;
 *         next = null;
 *     }
 * }
 */
public class Solution {
    public ListNode detectCycle(ListNode head) {
        Map<ListNode, Boolean> mp = new HashMap<>();

        while (head != null) {
            if (mp.containsKey(head)) {
                return head;
            }
            mp.put(head, true);
            head = head.next;
        }


        return null;
    }
}
```

## Remove Linked List Elements [Leetcode](https://leetcode.com/problems/remove-linked-list-elements/description/)

```java
/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
class Solution {
    public ListNode removeElements(ListNode head, int val) {
        if (head == null) return null;

        ListNode dummy = new ListNode(0);
        dummy.next = head;

        ListNode current = dummy;
        while (current.next != null) {
            if (current.next.val == val) {
                current.next = current.next.next;
            } else {
                current = current.next;
            }
        }    

        return dummy.next;
    }
}
```

### Odd Even Linked List [Leetcode](https://leetcode.com/problems/odd-even-linked-list/description/)

```java
/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
class Solution {
    public ListNode oddEvenList(ListNode head) {
        if (head == null) return head;
        ListNode odd = head;
        ListNode even = head.next;
        ListNode even_head = even;

        while (even != null && even.next != null) {
            odd.next = odd.next.next;
            even.next = even.next.next;

            odd = odd.next;
            even = even.next;
        }

        odd.next = even_head;

        return head;
    }
}
```


### Middle of the Linked List [Leetcode}(https://leetcode.com/problems/middle-of-the-linked-list/description/)

```java
/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
class Solution {
    public ListNode middleNode(ListNode head) {
        ListNode slow = head;
        ListNode fast = head;

        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }    

        return slow;
    }
}


/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
class Solution {
    public ListNode middleNode(ListNode head) {
        ListNode dummy = head;
        int totalNodes = 0;

        while (dummy != null) {
            totalNodes++;
            dummy = dummy.next;
        }

        totalNodes /= 2;
        while (totalNodes > 0) {
            head = head.next;
            totalNodes--;
        }

        return head;
    }
}
```


### 237. Delete Node in a Linked List [Leetcode](https://leetcode.com/problems/delete-node-in-a-linked-list/description/)


```java
/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode(int x) { val = x; }
 * }
 */
class Solution {
    public void deleteNode(ListNode node) {
        node.val = node.next.val;
        node.next = node.next.next;
    }
}
```

### Maximum Twin Sum of Linked List [Leetcode](https://leetcode.com/problems/maximum-twin-sum-of-a-linked-list/description/)

```java
/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
class Solution {
    public int pairSum(ListNode head) {
        ListNode prev = null;
        ListNode curr = head;
        ListNode next = null;

        int len = 0;
        while (curr != null) {
            len++;
            curr = curr.next;
        }     

        curr = head;
        len /= 2;

        while (len > 0) {
            next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
            len--;
        }

        int ans = 0;
        while (curr != null) {
            ans = ans > curr.val + prev.val ? ans : curr.val + prev.val;
            curr = curr.next;
            prev = prev.next;
        }

        return ans;
    }
}
```

### 2095. Delete the Middle Node of a Linked List [Leetcode](https://leetcode.com/problems/delete-the-middle-node-of-a-linked-list/description/)

```java
/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
class Solution {
    public ListNode deleteMiddle(ListNode head) {
        if (head == null || head.next == null) return null;
        
        ListNode fast = head;
        ListNode slow = head;
        ListNode prev = slow;

        while (fast != null && fast.next != null) {
            prev = slow;
            fast = fast.next.next;
            slow = slow.next;
        }

        prev.next = slow.next;

        return head;
    }
}
```

### Binary Number Linked List to Decimal [Leetcode](https://leetcode.com/problems/convert-binary-number-in-a-linked-list-to-integer/description/)

```java
/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
class Solution {
    public int getDecimalValue(ListNode head) {
        int total = 0;
        int k = 0;

        ListNode dummy = head;
        while (dummy != null) {
            k++;
            dummy = dummy.next;
        }

        k--;
        while (head != null) {
            total += head.val << k--;
            head = head.next;
        }

        return total;
    }
}
```

### 1721. Swapping Nodes in a Linked List [Leetcode](https://leetcode.com/problems/swapping-nodes-in-a-linked-list/description/)

```java
/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
class Solution {
    public ListNode swapNodes(ListNode head, int k) {
        ListNode left = head;
        ListNode right = head;
        ListNode curr = head;

        int counter = 0;
        while (curr != null) {
            counter++;

            if (counter < k) left = left.next;
            if (counter > k) right = right.next;

            curr = curr.next;
        }

        int temp = left.val;
        left.val = right.val;
        right.val = temp;

        return head;
    }
}
```

### Rotate List [Leetcode](https://leetcode.com/problems/rotate-list/description/)


```java
/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
class Solution {
    public ListNode rotateRight(ListNode head, int k) {
        if (head == null || head.next == null) return head;

        int len = 0;
        ListNode dummy = head;
        while (dummy != null) {
            len++;
            dummy = dummy.next;
        }

        k %= len;
        if (k == 0) return head;

        ListNode fast = head;
        ListNode slow = head;

        while (fast.next != null) {
            if (k > 0) {
                fast = fast.next;
                k--;
                continue;
            }

            fast = fast.next;
            slow = slow.next;
        }

        fast.next = head;
        ListNode newHead = slow.next;
        slow.next = null;

        return newHead;
    }
}
```

## (PriorityQueue) Merge K sorted list [Leetcode](https://leetcode.com/problems/merge-k-sorted-lists/)

```java
/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
class Solution {
    public ListNode mergeKLists(ListNode[] lists) {
        PriorityQueue<Integer> pq = new PriorityQueue<>();

        for (int i = 0; i < lists.length; i++) {
            ListNode list = lists[i];

            while (list != null) {
                pq.add(list.val);
                list = list.next;
            }
        }    

        ListNode head = new ListNode();
        ListNode dummy = head;

        while (!pq.isEmpty()) {
            dummy.next = new ListNode(pq.poll());
            dummy = dummy.next;
        }

        return head.next;
    }
}
```

## Tree

### Inorder Traversal [Leetcode](https://leetcode.com/problems/binary-tree-inorder-traversal/description/)

```java
/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
class Solution {
    public static void helper(TreeNode root, List<Integer> inorderList) {
        if (root == null) return;
        helper(root.left, inorderList);
        inorderList.add(root.val);
        helper(root.right, inorderList);
    }
    public List<Integer> inorderTraversal(TreeNode root) {
        List<Integer> inorderList = new ArrayList<>();
        helper(root, inorderList);
        return inorderList;
    }
}
```

### Same Tree [Leetcode](https://leetcode.com/problems/same-tree/)

```java
/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
class Solution {
    public boolean isSameTree(TreeNode p, TreeNode q) {
        if (p == null && q == null) return true;
        if (p == null || q == null) return false;
        else {
            if (p.val != q.val) {
                return false;
            }
        }

        return isSameTree(p.left, q.left) && isSameTree(p.right, q.right);
    }
}
```

### Balanced Binary Tree [Leetcode](https://leetcode.com/problems/balanced-binary-tree/description/)

```java
/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
class Solution {
    public int helper(TreeNode root) {
        if (root == null) return 0;
        int lh = helper(root.left);

        if (lh < 0) return lh;

        int rh = helper(root.right);
        if (rh < 0) return rh;

        if (Math.abs(lh - rh) > 1) {
            return -1;
        }

        return Math.max(lh, rh) + 1;
    }
    
    public boolean isBalanced(TreeNode root) {
        return helper(root) >= 0;
    }
}
```

### Symmetric Tree [Leetcode](https://leetcode.com/problems/symmetric-tree/description/)

```java
/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
class Solution {
    boolean dfs(TreeNode p, TreeNode q) {
        if (p == null && q == null) return true;
        if (p == null || q == null) return false;
        if (p.val != q.val) return false;
        
        return dfs(p.left, q.right) && dfs(p.right, q.left);
    }
    public boolean isSymmetric(TreeNode root) {
        return dfs(root.left, root.right);
    }
}
```

### Invert Binary Tree [Leetcode](https://leetcode.com/problems/invert-binary-tree/description/)

```java
/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
class Solution {
    public void helper(TreeNode root) {
        if (root == null) return;

        TreeNode node = root.left;
        root.left = root.right;
        root.right = node;

        helper(root.left);
        helper(root.right);
    }
    public TreeNode invertTree(TreeNode root) {
        if (root == null) return null;

        helper(root);    

        return root;
    }
}
```

### Valid BST [Leetcode](https://leetcode.com/problems/validate-binary-search-tree/description/)

```java
/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
class Solution {
    public boolean helper(TreeNode root, long left, long right) {
        if (root == null) return true;

        if (root.val <= left || root.val >= right) {
            return false;
        }

        return helper(root.left, left, root.val) && helper(root.right, root.val, right);
    }
    public boolean isValidBST(TreeNode root) {
        if (root == null) return true;

        return helper(root, Long.MIN_VALUE, Long.MAX_VALUE);    
    }
}
```

### K'th  Smallest in BST [Leetcode](https://leetcode.com/problems/kth-smallest-element-in-a-bst/description/)

```java
/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
class Solution {
    public int count, ans;
    public void helper(TreeNode root, int k) {
        if (root == null) return;

        helper(root.left, k);

        count++;
        if (count == k) {
            ans = root.val;
            return;
        }

        helper(root.right, k); 
    }

    public int kthSmallest(TreeNode root, int k) {
        count = 0;
        helper(root, k);
        return ans;
    }
}
```

### Sorted List to BST [Leetcode](https://leetcode.com/problems/convert-sorted-list-to-binary-search-tree/description/)

```java
/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
class Solution {
    public TreeNode sortedListToBST(ListNode head) {
        return helper(head, null); // head, tail
    }

    public TreeNode helper(ListNode head, ListNode tail) {
        if (head == tail) return null;

        ListNode mid = head;
        ListNode fast = head;

        while (fast != tail && fast.next != tail) {
            fast = fast.next.next;
            mid = mid.next;
        }

        TreeNode root = new TreeNode(mid.val);
        root.left = helper(head, mid);
        root.right = helper(mid.next, tail);

        return root;
    }
}
```

### Path Sum I [Leetcode]9https://leetcode.com/problems/path-sum/description/)

```java
/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
class Solution {
    public boolean hasPathSum(TreeNode root, int t) {
        if (root == null) return false;

        t -= root.val;
        if (root.left == null && root.right == null) return t == 0;
        return hasPathSum(root.left, t) || hasPathSum(root.right, t);
    }
}
```

### Path Sum II [Leetcode](https://leetcode.com/problems/path-sum-ii/description/)

```java
import java.util.ArrayList;
import java.util.List;

class TreeNode {
    int val;
    TreeNode left;
    TreeNode right;

    TreeNode() {}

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
    public List<List<Integer>> pathSum(TreeNode root, int t) {
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> temp = new ArrayList<>();

        if (root == null) {
            return ans;
        }

        dfs(root, t, temp, ans);
        return ans;
    }

    private void dfs(TreeNode root, int t, List<Integer> temp, List<List<Integer>> ans) {
        temp.add(root.val);

        if (root.left == null && root.right == null) {
            if (t == root.val) {
                ans.add(new ArrayList<>(temp));
            }
            temp.remove(temp.size() - 1);
            return;
        }

        if (root.left != null) {
            dfs(root.left, t - root.val, temp, ans);
        }
        if (root.right != null) {
            dfs(root.right, t - root.val, temp, ans);
        }

        temp.remove(temp.size() - 1);
    }

    public static void main(String[] args) {
        // Example usage
        Solution solution = new Solution();

        // Construct your binary tree
        TreeNode root = new TreeNode(5);
        root.left = new TreeNode(4);
        root.right = new TreeNode(8);
        root.left.left = new TreeNode(11);
        root.left.left.left = new TreeNode(7);
        root.left.left.right = new TreeNode(2);
        root.right.left = new TreeNode(13);
        root.right.right = new TreeNode(4);
        root.right.right.left = new TreeNode(5);
        root.right.right.right = new TreeNode(1);

        int targetSum = 22;
        List<List<Integer>> result = solution.pathSum(root, targetSum);

        // Print or use the result as needed
        System.out.println(result);
    }
}
```

## Dynamic Programming + Greedy

### Candy [Leetcode](https://leetcode.com/problems/candy/description/)

```java
class Solution {
    public int candy(int[] ratings) {
        int total = 0;

        int n = ratings.length;
        ArrayList<Integer> lc = new ArrayList<>(Collections.nCopies(n, 1));
        ArrayList<Integer> rc = new ArrayList<>(Collections.nCopies(n, 1));
    
        for (int i = 1; i < n; i++) {
            if (ratings[i-1] < ratings[i]) {
                lc.set(i, lc.get(i-1) + 1);
            }
        }

        for (int i = n - 2; i >= 0; i--) {
            if (ratings[i] > ratings[i+1]) {
                rc.set(i, rc.get(i+1) + 1);
            }
        }

        for (int i = 0; i < n; i++) {
            total += Math.max(rc.get(i), lc.get(i));
        }


        return total;
    }
}
```
