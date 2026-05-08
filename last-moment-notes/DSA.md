# DSA Problem 

- [DSA Problem](#dsa-problem)
  - [Fundamental](#fundamental)
    - [Sorting](#sorting)
    - [GCD](#gcd)
    - [POW(x, n)](#powx-n)
    - [SQRT (x)](#sqrt-x)
    - [Fibonacci Number](#fibonacci-number)
  - [Linear DS \& Famous](#linear-ds--famous)
    - [Can Place Flowers](#can-place-flowers)
    - [Product of Array Except Self](#product-of-array-except-self)
    - [Longest Consecutive Sequence](#longest-consecutive-sequence)
    - [Search Insert Position](#search-insert-position)
    - [Rotate Image](#rotate-image)
    - [Maximum Subarray](#maximum-subarray)
    - [Merged Intervals](#merged-intervals)
    - [Plus One](#plus-one)
    - [Add Binary](#add-binary)
    - [Set Matrix Zeros](#set-matrix-zeros)
    - [Search in Matrix (Sorted)](#search-in-matrix-sorted)
    - [Sort 0, 1, 2](#sort-0-1-2)
    - [Remove Duplicates from Sorted Array II](#remove-duplicates-from-sorted-array-ii)
    - [Remove Duplicates From Sorted List II](#remove-duplicates-from-sorted-list-ii)
    - [Merge Sorted Array](#merge-sorted-array)
    - [Best time to Buy and Sell Stock](#best-time-to-buy-and-sell-stock)
    - [Single Number](#single-number)
    - [Find Minimum in Rotated Sorted Array](#find-minimum-in-rotated-sorted-array)
    - [Excel Column - Title](#excel-column---title)
    - [Majority Element](#majority-element)
    - [Excel Sheet Col - Number](#excel-sheet-col---number)
    - [Rotate Array](#rotate-array)
    - [Evaluate Polish Notation](#evaluate-polish-notation)
    - [Isomorphic String](#isomorphic-string)
    - [Reverse Linked List](#reverse-linked-list)
    - [Delete Node from Linked List](#delete-node-from-linked-list)
    - [Power of Two](#power-of-two)
    - [First Bad Version](#first-bad-version)
    - [Move Zeros](#move-zeros)
    - [Max Consecutive Ones](#max-consecutive-ones)
    - [Power off Three](#power-off-three)
    - [Longest Increasing Subsequence ???????? Must Solved....](#longest-increasing-subsequence--must-solved)
    - [Remove Duplicate Letters ?????? Must Solved....](#remove-duplicate-letters--must-solved)
  - [Tree](#tree)
    - [Inorder Traversal - Stack](#inorder-traversal---stack)
    - [Validate BST](#validate-bst)
    - [LCA  in BST](#lca--in-bst)
    - [Same Tree](#same-tree)
    - [Invert Binary Tree](#invert-binary-tree)
    - [Symmetric Tree](#symmetric-tree)
    - [Binary Tree Level Order Traversal](#binary-tree-level-order-traversal)
    - [Maximum Depth or Height of Binary Tree](#maximum-depth-or-height-of-binary-tree)
    - [Minimum Depth or Height of Binary Tree](#minimum-depth-or-height-of-binary-tree)
    - [Path Sum I](#path-sum-i)
    - [Binary Tree Maximum Path Sum](#binary-tree-maximum-path-sum)
    - [Sorted Array to BST](#sorted-array-to-bst)
    - [Sorted List to BST](#sorted-list-to-bst)
    - [Balanced Binary Tree](#balanced-binary-tree)
  - [Graph](#graph)
    - [Number of Island](#number-of-island)
  - [Greedy](#greedy)
    - [Jump Game I](#jump-game-i)
    - [Jump Game II](#jump-game-ii)
    - [Gas Station](#gas-station)
    - [Candy](#candy)
  - [Dynamic Programming](#dynamic-programming)
    - [Minimum Path Sum](#minimum-path-sum)
    - [House Robber](#house-robber)


## Fundamental

### Sorting

Certainly! Here are implementations of bubble sort, insertion sort, selection sort, and merge sort in C++:

1. Bubble Sort:
```cpp
#include <iostream>

void bubbleSort(int arr[], int n) {
    for (int i = 0; i < n - 1; i++) {
        for (int j = 0; j < n - i - 1; j++) {
            if (arr[j] > arr[j + 1]) {
                // Swap arr[j] and arr[j+1]
                int temp = arr[j];
                arr[j] = arr[j + 1];
                arr[j + 1] = temp;
            }
        }
    }
}

int main() {
    int arr[] = {64, 34, 25, 12, 22, 11, 90};
    int n = sizeof(arr) / sizeof(arr[0]);
    bubbleSort(arr, n);

    std::cout << "Sorted array using Bubble Sort: ";
    for (int i = 0; i < n; i++) {
        std::cout << arr[i] << " ";
    }

    return 0;
}
```

2. Insertion Sort:
```cpp
#include <iostream>

void insertionSort(int arr[], int n) {
    for (int i = 1; i < n; i++) {
        int key = arr[i];
        int j = i - 1;
        
        while (j >= 0 && arr[j] > key) {
            arr[j + 1] = arr[j];
            j--;
        }
        
        arr[j + 1] = key;
    }
}

int main() {
    int arr[] = {64, 34, 25, 12, 22, 11, 90};
    int n = sizeof(arr) / sizeof(arr[0]);
    insertionSort(arr, n);

    std::cout << "Sorted array using Insertion Sort: ";
    for (int i = 0; i < n; i++) {
        std::cout << arr[i] << " ";
    }

    return 0;
}
```

3. Selection Sort:
```cpp
#include <iostream>

void selectionSort(int arr[], int n) {
    for (int i = 0; i < n - 1; i++) {
        int minIndex = i;
        for (int j = i + 1; j < n; j++) {
            if (arr[j] < arr[minIndex]) {
                minIndex = j;
            }
        }
        
        // Swap the found minimum element with the first element
        int temp = arr[i];
        arr[i] = arr[minIndex];
        arr[minIndex] = temp;
    }
}

int main() {
    int arr[] = {64, 34, 25, 12, 22, 11, 90};
    int n = sizeof(arr) / sizeof(arr[0]);
    selectionSort(arr, n);

    std::cout << "Sorted array using Selection Sort: ";
    for (int i = 0; i < n; i++) {
        std::cout << arr[i] << " ";
    }

    return 0;
}
```

4. Merge Sort:
```cpp
#include <iostream>
#include <vector>

void merge(std::vector<int>& arr, int left, int middle, int right) {
    int n1 = middle - left + 1;
    int n2 = right - middle;

    std::vector<int> leftArr(n1);
    std::vector<int> rightArr(n2);

    for (int i = 0; i < n1; i++) {
        leftArr[i] = arr[left + i];
    }
    for (int i = 0; i < n2; i++) {
        rightArr[i] = arr[middle + 1 + i];
    }

    int i = 0, j = 0, k = left;

    while (i < n1 && j < n2) {
        if (leftArr[i] <= rightArr[j]) {
            arr[k] = leftArr[i];
            i++;
        } else {
            arr[k] = rightArr[j];
            j++;
        }
        k++;
    }

    while (i < n1) {
        arr[k] = leftArr[i];
        i++;
        k++;
    }

    while (j < n2) {
        arr[k] = rightArr[j];
        j++;
        k++;
    }
}

void mergeSort(std::vector<int>& arr, int left, int right) {
    if (left < right) {
        int middle = left + (right - left) / 2;

        mergeSort(arr, left, middle);
        mergeSort(arr, middle + 1, right);

        merge(arr, left, middle, right);
    }
}

int main() {
    std::vector<int> arr = {64, 34, 25, 12, 22, 11, 90};
    int n = arr.size();
    mergeSort(arr, 0, n - 1);

    std::cout << "Sorted array using Merge Sort: ";
    for (int i = 0; i < n; i++) {
        std::cout << arr[i] << " ";
    }

    return 0;
}
```


### GCD

```c++
int calculateGCD(int a, int b) {
    while (b != 0) {
        int temp = b;
        b = a % b;
        a = temp;
    }
    return a;
}
```

### POW(x, n)

```c++
class Solution {
public:
    double myPow(double x, int n) {
        int p = abs(n);

        double ans = 1.0;

        while (p >= 1) {
            if (p %2 == 1) {
                ans *= x;
            }
            p /= 2;
            x *= x;
        }

        return n <0 ? 1/ans : ans;
    }
};
```

### SQRT (x)

```c++
class Solution {
public:
    int mySqrt(int x) {
        if (x <= 1) return x;
        
        long l = 1;
        long h = x;
        
        while (l < h) {
            long mid = l + (h - l) / 2;
            
            if (mid * mid > (long) x) {
                h = mid;
            } else {
                l = mid + 1;
            }
        }
        
        return (int) (l - 1);
    }
};
```

### Fibonacci Number

```c++
int fibonacci(int n) {
    if (n <= 1) {
        return n;
    } else {
        return fibonacci(n - 1) + fibonacci(n - 2);
    }
}
```

## Linear DS & Famous 

### Can Place Flowers

```c++
class Solution {
public:
    bool canPlaceFlowers(vector<int>& f, int n) {
        for (int i = 0; i < size(f); i++) {
            if (f[i] == 0) {
                int prev = (i == 0 or f[i-1] == 0) ? 0 : 1 ;
                int next = (i == f.size() - 1 || f[i+1] == 0) ? 0 : 1;

                if (prev == 0 and next == 0) {
                    f[i] = 1;
                    n--;
                }
            }
        }

        return n <= 0;
    }
};
```

### Product of Array Except Self

```c++
class Solution {
public:
    vector<int> productExceptSelf(vector<int>& nums) {
        int n(size(nums));

        vector<int> ans(n, 0);
        int mul1 = 1;
        int mul2 = 1;

        int zc = 0;
        for (int num : nums) {
            if (num == 0) {
                zc++;
                if (zc > 1) {
                    return ans;
                }
            } else {
                mul1 *= num;
            }
            mul2 *= num;
        }

        for (int i = 0; i < n; i++) {
            if (nums[i] == 0) ans[i] = mul1;
            else ans[i] = mul2 / nums[i];
        }

        return ans;
    }
};
```

###  Longest Consecutive Sequence

```c++
class Solution {
public:
    int longestConsecutive(vector<int>& nums) {
        if (nums.size() == 0) return 0;
        
        sort(nums.begin(), nums.end());
        
        int counter(1), ret(0);
        for (int i = 1; i < nums.size(); i++) {
            if (nums[i] - 1 == nums[i-1]) {
                counter++;
            } else if (nums[i] == nums[i-1]) {
                continue;
            } else {
                ret = max(ret, counter);
                counter = 1;
            }
        }
        
        return max(ret, counter);
    }
};
```

### Search Insert Position

```c++
class Solution {
public:
    int searchInsert(vector<int>& nums, int target) {
        int l = 0;
        int h = nums.size();
        
        while (l < h) {
            int mid = l + (h - l) / 2;
            
            if (nums[mid] >= target) {
                h = mid;
            } else {
                l = mid + 1;
            }
        }
        
        return l;
    }
};
```

### Rotate Image

```c++
class Solution {
public:
    void rotate(vector<vector<int>>& matrix) {
        // transpose matrix: swap(matrix[i][j], matrix[j][i])
        // reverse each row of new transpose matrix
        
        int n(size(matrix));
        
        // transpose
        for (int i = 0; i < n; i++) {
            for (int j = i; j < n; j++) {
                swap(matrix[i][j], matrix[j][i]);
            }
        }
        
        // reverse
        for (int i = 0; i < n; i++) {
            reverse(matrix[i].begin(), matrix[i].end());
        }
    }
};
```

### Maximum Subarray

```c++
class Solution {
public:
    int maxSubArray(vector<int>& nums) {
        int ans = INT_MIN;
        
        int sum = 0;
        for (auto num : nums) {
            sum += num;
            
            if (sum > ans) {
                ans = sum;
            }
            
            if (sum < 0) sum = 0; // negative value 
        }
        
        return ans;
    }
};
```

### Merged Intervals

```c++
class Solution {
public:
    vector<vector<int>> merge(vector<vector<int>>& intervals) {
        if (intervals.size() <= 1) return intervals;
        sort(intervals.begin(), intervals.end());

        vector<vector<int>> merged;
        merged.push_back(intervals[0]);

        for (int i = 1; i < intervals.size(); i++) {
            if (merged.back()[1] >= intervals[i][0]) {
                merged.back()[1] = max(merged.back()[1], intervals[i][1]);
            } else {
                merged.push_back(intervals[i]);
            }
        }

        return merged;
    }
};
```

### Plus One

```markdown
Input: digits = [1,2,3]
Output: [1,2,4]
```

```c++
class Solution {
public:
    vector<int> plusOne(vector<int>& digits) {
        int n = digits.size();
        
        for(int i = n - 1; i >= 0; i--) {
            if (digits[i] < 9) {
                digits[i] += 1;
                return digits;
            } else {
                digits[i] = 0;
            }
        }
        
        if (digits[0] == 0) {
            digits.insert(digits.begin(), 1);
        }
        
        return digits;
    }
};
```
### Add Binary

```markdown

```
Input: a = "11", b = "1"
Output: "100"
```c++
class Solution {
public:
    string addBinary(string a, string b) {
        string result = "";
        int carry = 0;
        int i = a.size() - 1;
        int j = b.size() - 1;
        
        while (i >= 0 or j >= 0 or carry > 0) {
            int sum = carry;
            
            if (i >= 0) {
                sum += a[i] - '0';
                i--;
            }
            
            if (j >= 0) {
                sum += b[j] - '0';
                j--;
            }
            
            carry = sum / 2;
            result = char(sum % 2 + '0') + result;
        }
        
        return result;
    }
};
```

### Set Matrix Zeros

```c++
class Solution {
    public void setZeroes(int[][] matrix) {
        int r = matrix.length;
        int c = matrix[0].length;

        int [] row = new int[r];  // defualt zero
        int [] col = new int[c];

        for (int i = 0; i < r; i++) {
            for (int j = 0; j < c; j++) {
                if (matrix[i][j] == 0) {
                    row[i] = 1;
                    col[j] = 1;
                }
            }
        }

        for (int i = 0; i < r; i++) {
            for (int j = 0; j < c; j++) {
                if (row[i] == 1 || col[j] == 1) {
                    matrix[i][j] = 0;
                }
            }
        }
    }
}   
```

### Search in Matrix (Sorted)

```c++
class Solution {
public:
    bool searchMatrix(vector<vector<int>>& m, int target) {
        int low = 0;
        int high = m.size() * m[0].size() - 1;

        while (low <= high) {
           int mid = low + (high - low) / 2;

           int x = mid / m[0].size();
           int y = mid % m[0].size();

           if (m[x][y] == target) return true;
           else if (m[x][y] > target) {
               high = mid - 1;
           } else {
               low = mid + 1;
           }
        }

        return false;
    }
};
```

### Sort 0, 1, 2

```c++
class Solution {
    public void swap(int[] nums, int idx1, int idx2) {
        int temp = nums[idx1];
        nums[idx1] = nums[idx2];
        nums[idx2] = temp;
    }
    public void sortColors(int[] nums) {
        int low = 0;
        int mid = 0;
        int high = nums.length - 1;

        while (mid <= high) {
            if (nums[mid] == 0) {
                swap(nums, low, mid);
                low++;
                mid++;
            } else if (nums[mid] == 1) {
                mid++;
            } else {
                swap(nums, mid, high);
                high--;
            }
        }
    }
}
```

### Remove Duplicates from Sorted Array II

```markdown
Input: nums = [0,0,1,1,1,1,2,3,3]
Output: 7, nums = [0,0,1,1,2,3,3,_,_]
```

```c++
class Solution {
public:
    int removeDuplicates(vector<int>& nums) {
        int k(0), c(1);
        int num = nums[0];
        
        // [1,1,1,2,2,3]
        for (int i = 1; i < size(nums); i++) {
            if (nums[i] != num) {
                nums[k++] = num;
                if (c > 1) {
                    nums[k++] = num;
                }
                c = 0;
                num = nums[i];
            } 
            c++;
        }
        
        nums[k++] = num;
        if (c > 1) {
            nums[k++] = num;
        }
        
        return k;
    }
};
```

### Remove Duplicates From Sorted List II

![images](images/list2.jpg)

```c++
/**
 * Definition for singly-linked list.
 * struct ListNode {
 *     int val;
 *     ListNode *next;
 *     ListNode() : val(0), next(nullptr) {}
 *     ListNode(int x) : val(x), next(nullptr) {}
 *     ListNode(int x, ListNode *next) : val(x), next(next) {}
 * };
 */
class Solution {
public:
    ListNode* deleteDuplicates(ListNode* head) {
        if (!head or !head->next) return head;

        ListNode* prev = head;
        ListNode* next = prev->next;

        while (next) {
            if (prev->val == next->val) {
                prev->next = next->next;
            } else {
                prev = prev->next;
            }

            next = prev->next;
        }   
        // p n
        // 1 1 2 3 3 
        // 1 2 3 3 

        return head;
    }
};
```

### Merge Sorted Array

```text
Input: nums1 = [1,2,3,0,0,0], m = 3, nums2 = [2,5,6], n = 3
Output: [1,2,2,3,5,6]
```

```c++
class Solution {
public:
    void merge(vector<int>& nums1, int m, vector<int>& nums2, int n) {
        int k = m + n - 1;
        int i = m - 1;
        int j = n - 1;
        
        // [1,2,3,0,0,0]
        // [2,5,6]
        // 3 <> 6 -> [1,2,3,0,0,6] j-- 
        // 3 <> 5 -> [1,2,3,0,5,6] j--
        // 3 <> 2 -> [1,2,3,3,5,6] i--
        // 2 <> 2 -> [1,2,2,3,5,6] j--
        
        // break loop : already sorted 
        
        // [2,5,6,0,0,0]
        // [1,2,3]
        // 6 <> 3 -> [2,5,6,0,0,6] i--
        // 5 <> 3 -> [2,5,6,0,5,6] i--
        // 2 <> 3 -> [2,5,6,3,5,6] j--
        // 2 <> 3 -> [2,5,2,3,5,6] i--
        
        // loop break
        // rest is for j loop
        
        while (i >= 0 and j >= 0) {
            if (nums1[i] <= nums2[j]) {
                nums1[k--] = nums2[j--];
            } else {
                nums1[k--] = nums1[i--];
            }
        }

        while (j >= 0) {
            nums1[k--] = nums2[j--];
        }
    }
};
```

### Best time to Buy and Sell Stock

```
Input: prices = [7,1,5,3,6,4]
Output: 5
```

```c++
class Solution {
public:
    int maxProfit(vector<int>& prices) {
        int profit = 0;
        int left = 0;
        int right = 1;
        
        while (right < prices.size()) {
            if (prices[left] < prices[right]) {
                profit = max(profit, prices[right] - prices[left]);
                right++;
            } else {
                left = right;
                right++;
            }
        }
        
        return profit;
    }
};
```

### Single Number

```c++
class Solution {
public:
    int singleNumber(vector<int>& nums) {
        int res = 0;
        
        for (auto num : nums) {
            res ^= num;
        }
        
        return res;
    }
};
```

### Find Minimum in Rotated Sorted Array

- **Note**: All numbers are Unique 

```c++
class Solution {
public:
    int findMin(vector<int>& nums) {
        int low = 0;
        int high = nums.size() - 1;
        int ans = INT_MAX;
        
        while (low <= high) {
            int mid = low + (high - low) / 2;
            
            if (nums[low] <= nums[mid]) {
                ans = min(ans, nums[low]);
                low = mid + 1;
            } else {
                ans = min(ans, nums[mid]);
                high = mid - 1;
            }
        }
        
        return ans;
    }
};
```

### Excel Column - Title

```
Input: columnNumber = 28
Output: "AB"
```

```c++
class Solution {
public:
    string convertToTitle(int col) {
        string title = "";

        while (col > 0) {
            col--;

            title = char('A' + (col % 26)) + title;
            col /= 26;
        }

        return title;
    }
};
```

### Majority Element

```c++
class Solution {
public:
    int majorityElement(vector<int>& nums) {
        int num = nums[0];
        int count = 1;
        
        for (int i = 1; i < nums.size(); i++) {
            if (nums[i] == num) {
                count++;
            } else {
                count--;
                
                if (count < 0) {
                    num = nums[i];
                    count = 1;
                }
            }
        }
        
        return num;
    }
};
```

### Excel Sheet Col - Number

```
Input: columnTitle = "AB"
Output: 28
```

```c++
class Solution {
public:
    int titleToNumber(string s) {
        int col_no = 0;

        for (char c : s) {
            col_no = col_no * 26 + (c - 'A' + 1);
        }

        return col_no;
    }
};
```

### Rotate Array

```c++
class Solution {   
    public void rotate(int[] nums, int k) {
        int n = nums.length;
        k %= n;
        
        if (k == 0) return;
        
        int [] temp = new int[n];
        
        // 
        // [1,2,3,4,5,6,7], k = 3
        int idx = 0;
        for (int i = n - k; i < n; i++) {
            temp[idx++] = nums[i];       
        }
        
        for (int i = 0; i < n - k; i++) {
            temp[idx++] = nums[i];
        }
        
        for (int i = 0; i < n; i++) {
            nums[i] = temp[i];
        }
    }
}
```

### Evaluate Polish Notation

```c++
class Solution {
public:
    int evalRPN(vector<string>& tokens) {
        stack<int> s;
        
        for (string c : tokens) {
            if(c == "+" or c == "-" or c == "*" or c == "/") {
                int b = s.top(); s.pop();
                int a = s.top(); s.pop();
                
                if (c == "+") {
                    s.push(a + b);    
                } else if (c == "-") {
                    s.push(a - b);    
                } else if (c == "*") {
                    s.push(a * b);    
                } else if (c == "/") {
                    s.push(a / b);    
                }
            } else {
                s.push(stoi(c));
            }
            // cout << s.top() << endl;
        }
        
        return s.top();
    }
};

```

### Isomorphic String

```
Input: s = "egg", t = "add"
Output: true
```

```c++
class Solution {
public:
    bool isIsomorphic(string s, string t) {
        int sf[256] = {0};
        int tf[256] = {0};
        
        for (int i = 0; i < s.size(); i++) {
            if (sf[s[i]] != tf[t[i]]) return false;
            sf[s[i]] = tf[t[i]] = i + 1;
        }
        
        return true;
    }
};
```

### Reverse Linked List

![images](images/rev1ex1.jpg)

```c++
class Solution {
public:
    ListNode* reverseList(ListNode* head) {
        ListNode* curr = head, *prev = nullptr, *next = nullptr;

        while (curr) {
            next = curr->next;
            curr->next = prev;
            prev = curr;
            curr = next;
        }

        return prev;
    }
};
```

### Delete Node from Linked List

```c++
class Solution {
public:
    void deleteNode(ListNode* node) {
        node->val = node->next->val;
        node->next = node->next->next;
    }
};
```

### Power of Two

```c++
class Solution {
public:
    bool isPowerOfTwo(int n) {
        return n > 0 and __builtin_popcount(n) == 1 ? true : false;    
    }
};
```

### First Bad Version

```c++
class Solution {
public:
    int firstBadVersion(int n) {
        // define search space
        int low = 1;
        int high = n;
        
        while (low < high) {
            int mid = low + (high - low) / 2;
            
            if (isBadVersion(mid)) {
                high = mid;
            } else {
                low = mid + 1;
            }
        }
        
        return low;
    }
};
```

### Move Zeros

```c++
class Solution {
    public void moveZeroes(int[] nums) {
        int idx = 0;

        // [1,3,12,0,0]
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] != 0) {
                int temp = nums[i];

                nums[i] = 0;

                nums[idx++] = temp;
            }
        }
    }
}
```

### Max Consecutive Ones

```c++
class Solution {
public:
    int findMaxConsecutiveOnes(vector<int>& nums) {
        int mx = 0;
        
        int count;
        for (int i = 0; i < nums.size(); i++) {
            count = 0;
            if (nums[i] == 1) {
                count++;
                i++;
                while (i < nums.size() and nums[i] == 1) {
                    count++;
                    i++;
                }
            }
            mx = max(count, mx);
        }
        
        return max(mx, count);
    }
};
```

### Power off Three


```c++
class Solution {
public:
    bool isPowerOfThree(int n) {
        if (n <= 0) return false;
        
        // toto power hobe
        // double log3 = log10(n) / log10(3);
        // return log3 - int(log3) == 0;
    
        while (n % 3 == 0) {
            n /= 3;
        }
        
        return n == 1;
    }
};
```

### Longest Increasing Subsequence ???????? Must Solved....

### Remove Duplicate Letters ?????? Must Solved....

## Tree

### Inorder Traversal - Stack 

```c++
class Solution {
public:
    vector<int> inorderTraversal(TreeNode* root) {
        vector<int> ans; 
        stack<TreeNode*> st;
        
        while (true) {
            if (root) {
                st.push(root);
                root = root->left;
            } else {
                if (st.empty()) break;
                root = st.top();
                st.pop();
                
                ans.push_back(root->val);
                root = root->right;
            }
        }
        
        return ans;
    }
};
```

### Validate BST

```c++
class Solution {
public:
    bool helper(TreeNode* root, long left, long right) {
        if (!root) return true;

        if (root->val <= left or root->val >= right) {
            return false;
        }

        return helper(root->left, left, root->val) and helper(root->right, root->val, right);
    }
    bool isValidBST(TreeNode* root) {
        if (!root) return true;

        return helper(root, LONG_MIN, LONG_MAX);
    }
};
```

### LCA  in BST

![images](images/binarysearchtree_improved.png)

```
Input: root = [6,2,8,0,4,7,9,null,null,3,5], p = 2, q = 8
Output: 6
Explanation: The LCA of nodes 2 and 8 is 6.
```

```c++
class Solution {
public:
    TreeNode* lowestCommonAncestor(TreeNode* root, TreeNode* p, TreeNode* q) {
        if (root == nullptr) return root;

        if (p->val < root->val and q->val < root->val) {
            return lowestCommonAncestor(root->left, p, q);
        } else if (p->val > root->val and q->val > root->val) {
            return lowestCommonAncestor(root->right, p, q);
        }  else {
            return root;
        }
    }
};
```

### Same Tree

![images](images/sametree.jpg)

```c++
class Solution {
public:
    bool dfs(TreeNode* p, TreeNode* q) {
        if (!p and !q) return true;
        if (!p or !q) return false;
        if (p->val != q->val) return false;
        
        return dfs(p->left, q->left) and dfs(p->right, q->right);
    }
    bool isSameTree(TreeNode* p, TreeNode* q) {
        return dfs(p, q);
    }
};
```

### Invert Binary Tree

![images](images/invert1-tree.jpg)

```c++
class Solution {
public:
    TreeNode* invertTree(TreeNode* root) {
        if (!root) return nullptr;

        swap(root->left, root->right);
        
        invertTree(root->left);
        invertTree(root->right);

        return root; 
    }
};
```

### Symmetric Tree

![images](images/symtree1.jpg)

```c++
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

### Binary Tree Level Order Traversal

```c++
class Solution {
public:
    vector<vector<int>> levelOrder(TreeNode* root) {
        vector<vector<int>> ans;
        
        if (root == nullptr) return ans;
        
        queue<TreeNode*> q;
        q.push(root);
        
        while (!q.empty()) {
            int len = q.size();
            
            vector<int> temp;
            while (len--) {
                TreeNode* node = q.front();
                temp.push_back(node->val);
                
                q.pop();
                
                if (node->left) q.push(node->left);
                if (node->right) q.push(node->right);
            }
            
            ans.push_back(temp);
        }
        
        return ans;
    }
};
```

### Maximum Depth or Height of Binary Tree

![images](images/tmp-tree.jpg)

```c++
class Solution {
public:
    int helper(TreeNode* root) {
        if (!root) return 0;

        int left = helper(root->left);
        int right = helper(root->right);

        return 1 + max(left, right);
    } 
    int maxDepth(TreeNode* root) {
        return helper(root);      
    }
};
```

### Minimum Depth or Height of Binary Tree

```c++
class Solution {
public:
    int minDepth(TreeNode* root) {
        int depth = 0;
        if (!root) return depth;
        queue<TreeNode*> q;
        q.push(root);
        
        while(!q.empty()) {
            depth++;
            int size = q.size();
            
            while(size--) {
                TreeNode* node = q.front();
                q.pop();
                if (!node->left and !node->right) return depth;
                if (node->left) q.push(node->left);
                if (node->right) q.push(node->right);
            }
        }
        
        return -1;
    }
};
```

### Path Sum I

![images](images/pathsum1.jpg)

```c++
class Solution {
public:
    bool hasPathSum(TreeNode* root, int targetSum) {
        if (!root) return false;
        targetSum -= root->val;

        if (!root->left and !root->right) return targetSum == 0;
        return hasPathSum(root->left, targetSum)or hasPathSum(root->right, targetSum);
    }
};
```

### Binary Tree Maximum Path Sum

```c++
class Solution {
public:
    int maxPathSum(TreeNode* root) {
        // this problem same as diameter finding problem
        int res = INT_MIN;
        dfs(root, res);

        return res;
    }

    int dfs(TreeNode* root, int & res) {
        if (!root) return 0;
        int left = dfs(root->left, res);
        int right = dfs(root->right, res);
    
        left = max(left, 0);
        right = max(right, 0);

        res = max(res, left + right + root->val);
        return root->val + max(left, right);
    }

};
```

### Sorted Array to BST

```c++
class Solution {
public:
    TreeNode* helper(vector<int>& nums, int l, int h) {
        if (l > h) return nullptr;          // l > h -> return nullptr
        int mid = l + (h - l) / 2;

        TreeNode* node = new TreeNode(nums[mid]);
        node->left = helper(nums, l, mid - 1); // mid - 1
        node->right = helper(nums, mid + 1, h); // mid + 1

        return node;
    }
    TreeNode* sortedArrayToBST(vector<int>& nums) {
        if (nums.size() == 0) return nullptr;

        return helper(nums, 0, nums.size() - 1);
    }
};
```

### Sorted List to BST

![images](images/linked.jpg)

```c++
class Solution {
public:
    TreeNode* sortedListToBST(ListNode* head) {
        return create(head, nullptr); // head, tail
    }

    TreeNode* create(ListNode* head, ListNode* tail) {
        if (head == tail) return nullptr;

        // find middle node
        ListNode* mid = head;
        ListNode* fast = head;

        while (fast != tail and fast->next != tail) {
            mid = mid->next;
            fast = fast->next->next;
        }

        TreeNode* root = new TreeNode(mid->val);
        root->left = create(head, mid);
        root->right = create(mid->next, tail);

        return root;
    }
};
```

### Balanced Binary Tree

```c++
class Solution {
public:
    int helper(TreeNode* root) {
        if (!root) return 0;

        int lh = helper(root->left);
        if (lh == -1) return -1;

        int rh = helper(root->right);
        if (rh == -1) return -1;

        if (abs(lh-rh) > 1) return -1;

        return max(lh, rh) + 1;
    }
    bool isBalanced(TreeNode* root) {
        if (!root) return true;
        return helper(root) != -1;    
    }
};
```

## Graph

### Number of Island

```
Input: grid = [
  ["1","1","0","0","0"],
  ["1","1","0","0","0"],
  ["0","0","1","0","0"],
  ["0","0","0","1","1"]
]
Output: 3
```

```c++
class Solution {
public:
    void dfs(vector<vector<char>> &grid, int x, int y) {
        if (x < 0 or x >= grid.size() or y < 0 or y >= grid[0].size() or grid[x][y] == '0') {
            return;
        }
        
        grid[x][y] = '0';
        
        dfs(grid, x + 1, y);
        dfs(grid, x - 1, y);
        dfs(grid, x, y - 1);
        dfs(grid, x, y + 1);
    }
    
    int numIslands(vector<vector<char>>& grid) {
        int count = 0;
        
        for (int i = 0; i < grid.size(); i++) {
            for (int j = 0; j < grid[0].size(); j++) {
                if (grid[i][j] == '1') {
                    count++;
                    dfs(grid, i, j);
                }
            }
        }
        
        return count;
    }
};
```


## Greedy

### Jump Game I

```c++
class Solution {
public:
    bool canJump(vector<int>& nums) {
        int reachable = 0;
        int i = 0;
        
        while (i < size(nums)) {
            if (reachable < i) {
                return false;
            }
            
            reachable = max(reachable, i + nums[i]);
            if (reachable >= nums.size()) return true;
            i++;
        }
        
        return true;
    }
};
```

### Jump Game II

```markdown
Input: nums = [2,3,1,1,4]
Output: 2
```

```c++
class Solution {
    public int jump(int[] nums) {
        int jumpCounter = 0;
        int left = 0;
        int right = 0;

        while (right < nums.length - 1) {
            int farthest = 0;

            for (int i = left; i <= right; i++) {
                farthest = Math.max(farthest, i + nums[i]);
            }
            
            left = right + 1;
            right = farthest;
            jumpCounter++;
        }       

        return jumpCounter;
    }
}
```

### Gas Station

```
Input: gas = [1,2,3,4,5], cost = [3,4,5,1,2]
Output: 3
Explanation:
Start at station 3 (index 3) and fill up with 4 unit of gas. Your tank = 0 + 4 = 4
Travel to station 4. Your tank = 4 - 1 + 5 = 8
Travel to station 0. Your tank = 8 - 2 + 1 = 7
Travel to station 1. Your tank = 7 - 3 + 2 = 6
Travel to station 2. Your tank = 6 - 4 + 3 = 5
Travel to station 3. The cost is 5. Your gas is just enough to travel back to station 3.
Therefore, return 3 as the starting index.
```

```c++
class Solution {
public:
    int canCompleteCircuit(vector<int>& gas, vector<int>& cost) {
        int state = 0, total = 0;
        int tgas = 0;
        int tcost = 0;
        
        for (int i = 0; i< gas.size(); i++) {
            total += gas[i] - cost[i];
            
            tgas += gas[i];
            tcost += cost[i];
            
            if (total < 0) {
                total = 0;
                state = i + 1;
            }
        }
        
        if (tgas < tcost) return -1;
        return state;
    }
};
```

### Candy

```c++
class Solution {
public:
    int candy(vector<int>& ratings) {
        int n = ratings.size();
        
        vector<int> lcandies(n, 1); // req-1
        vector<int> rcandies(n, 1);
        
        // left to right
        for (int i = 1; i < n; i++) {
            if (ratings[i-1] < ratings[i]) {
                lcandies[i] = lcandies[i-1] + 1;
            }
        }
        
        // right to left
        for (int i = n - 2; i >= 0; i--) {
            if (ratings[i] > ratings[i+1]) {
                rcandies[i] = rcandies[i+1] + 1;
            }
        }
        
        int total = 0;
        for (int i = 0; i < n; i++) {
            total += max(rcandies[i], lcandies[i]);
        }
        
        return total;
    }
};
```

## Dynamic Programming

### Minimum Path Sum

```c++
class Solution {
public:
    int minPathSum(vector<vector<int>>& grid) {
        int m = grid.size();
        int n = grid[0].size();

        // Create a DP array to store minimum path sums
        vector<vector<int>> dp(m, vector<int>(n, 0));

        // Initialize the top-left cell
        dp[0][0] = grid[0][0];

        // Initialize the first row
        for (int j = 1; j < n; j++) {
            dp[0][j] = dp[0][j - 1] + grid[0][j];
        }

        // Initialize the first column
        for (int i = 1; i < m; i++) {
            dp[i][0] = dp[i - 1][0] + grid[i][0];
        }

        // Fill in the DP array iteratively
        for (int i = 1; i < m; i++) {
            for (int j = 1; j < n; j++) {
                // Choose the minimum path from the cell above or the cell to the left
                dp[i][j] = min(dp[i - 1][j], dp[i][j - 1]) + grid[i][j];
            }
        }

        // The bottom-right cell contains the minimum path sum
        return dp[m - 1][n - 1];
    }
};

```

### House Robber 

```c++
class Solution {
public:
    int rob(vector<int>& nums) {
        int inclusive = 0;
        int exclusive = 0;
        
        for (int num : nums) {
            // এখানে আমরা ইঙ্কলুসিভ, এক্সক্লুসিভ টেকনিক ইউজ করেছি, 
            // erpor maximum record korechi....
            // first store old inlcusive in out temp variable 
            // then update inclusive = max(exclusive + cur_num, inclusive);
            // and finally update exlusive = temp or old_inclusive;

            // [1,2,3,1]
            // 
            int temp = inclusive;
            inclusive = max(exclusive + num, inclusive);
            exclusive = temp;
        }
        
        return inclusive;
    }
};
```