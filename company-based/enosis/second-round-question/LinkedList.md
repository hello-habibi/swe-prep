# Leetcode Linked List Problem with Solution

- [Leetcode Linked List Problem with Solution](#leetcode-linked-list-problem-with-solution)
    - [2. Add Two Numbers](#2-add-two-numbers)
    - [19. Remove Nth Node From End of List](#19-remove-nth-node-from-end-of-list)
    - [2816. Double a Number Represented as a Linked List](#2816-double-a-number-represented-as-a-linked-list)
    - [21. Merge Two Sorted Lists](#21-merge-two-sorted-lists)
    - [23. Merge k Sorted Lists](#23-merge-k-sorted-lists)


### 2. Add Two Numbers

You are given two non-empty linked lists representing two non-negative integers. The digits are stored in reverse order, and each of their nodes contains a single digit. Add the two numbers and return the sum as a linked list.

You may assume the two numbers do not contain any leading zero, except the number 0 itself.

```cpp
class Solution {
public:
    ListNode* addTwoNumbers(ListNode* l1, ListNode* l2) {
        ListNode* head = l1;
        ListNode* dummy = head;
        
        int carry = 0;
        while (l1 or l2 or carry) {
            if (l1) {
                carry += l1->val;
                l1 = l1->next;
            }
            
            if (l2) {
                carry += l2->val;
                l2 = l2->next;
            }
            
            dummy->next = new ListNode(carry%10);
            carry /= 10;
            dummy = dummy->next;
        }
        
        return head->next;
    }
};
```

### 19. Remove Nth Node From End of List

`Given the head of a linked list, remove the nth node from the end of the list and return its head.`

```cpp
class Solution {
public:
    ListNode* removeNthFromEnd(ListNode* head, int n) {
        ListNode* dummy = new ListNode(0, head);
        ListNode* fast = dummy, *slow = dummy;
        
        while (fast) {
            if (n >= 0) {
                fast = fast->next;
                n--;
                continue;
            }
            
            slow = slow->next;
            fast = fast->next;
        }
        slow->next = slow->next->next;            

        return dummy->next;
    }
};
```

### 2816. Double a Number Represented as a Linked List

```
Input:  1 2 7
Output: 2 5 4
```

```cpp
class Solution {
public:
    ListNode* reverseList(ListNode* head) {
        ListNode* prev = nullptr;
        ListNode* curr = head;
        ListNode* next = nullptr;
        
        while (curr) {
            next = curr->next;
            curr->next = prev;
            prev = curr;
            curr = next;
        }
        
        return prev;
    }
    ListNode* doubleIt(ListNode* head) {
        ListNode* rev = reverseList(head);
        ListNode* dummy = rev;
        ListNode* temp;
        
        int carry = 0;
        while (dummy) {
            carry += (dummy->val * 2);
            
            dummy->val = carry % 10;
            carry /= 10;
            
            temp = dummy;
            dummy = dummy->next;
        }
        
        if (carry) {
            temp->next = new ListNode(carry);
        }
        
        return reverseList(rev);
    }
};
```

### 21. Merge Two Sorted Lists

```c++
class Solution {
public:
    ListNode* mergeTwoLists(ListNode* list1, ListNode* list2) {
        ListNode* dummy = new ListNode(0); 
        ListNode* ret = dummy;
        
        while (list1 and list2) {
            if (list1->val < list2->val) {
                dummy->next = list1;
                list1 = list1->next;
            } else {
                dummy->next = list2;
                list2 = list2->next;
            }
            
            dummy = dummy->next;
        }
        
        if (list1) {
            dummy->next = list1;
        }
        
        if (list2) {
            dummy->next = list2;
        }
        
        return ret->next;
    }
};
```

### 23. Merge k Sorted Lists

You are given an array of k linked-lists lists, each linked-list is sorted in ascending order.

Merge all the linked-lists into one sorted linked-list and return it.

```
Example 1:

Input: lists = [[1,4,5],[1,3,4],[2,6]]
Output: [1,1,2,3,4,4,5,6]
Explanation: The linked-lists are:
[
  1->4->5,
  1->3->4,
  2->6
]
merging them into one sorted list:
1->1->2->3->4->4->5->6
```

**Using multiset or multimap**

```cpp
class Solution {
public:
    ListNode* mergeKLists(vector<ListNode*>& lists) {
        multimap<int, ListNode*> mp;
        
        for (auto list : lists) {
            while (list) {
                mp.insert({list->val, list});
                list = list->next;
            }
        }
        
        ListNode* head = new ListNode();
        ListNode* dummy = head;
        
        for (auto it : mp) {
            dummy->next = it.second;
            dummy = dummy->next;
        }
        
        return head->next;
    }
};
```

