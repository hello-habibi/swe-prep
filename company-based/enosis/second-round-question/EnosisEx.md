# Enosis EX-Q Solution

- [Enosis EX-Q Solution](#enosis-ex-q-solution)
    - [Print Repeated Elements](#print-repeated-elements)
    - [IP Address Validation](#ip-address-validation)
    - [68. Text Justification](#68-text-justification)
    - [Print 1 2 .. 9 10 9 .. 2 1](#print-1-2--9-10-9--2-1)
    - [394. Decode String](#394-decode-string)


### Print Repeated Elements

1. Sort and check.
2. Map -> count or find.
3. Set -> count or find.

### IP Address Validation

Given a string queryIP, return "IPv4" if IP is a valid IPv4 address, "IPv6" if IP is a valid IPv6 address or "Neither" if IP is not a correct IP of any type.

A valid IPv4 address is an IP in the form "x1.x2.x3.x4" where 0 <= xi <= 255 and xi cannot contain leading zeros. For example, "192.168.1.1" and "192.168.1.0" are valid IPv4 addresses while "192.168.01.1", "192.168.1.00", and "192.168@1.1" are invalid IPv4 addresses.

A valid IPv6 address is an IP in the form "x1:x2:x3:x4:x5:x6:x7:x8" where:

    1 <= xi.length <= 4
    xi is a hexadecimal string which may contain digits, lowercase English letter ('a' to 'f') and upper-case English letters ('A' to 'F').
    Leading zeros are allowed in xi.

For example, "2001:0db8:85a3:0000:0000:8a2e:0370:7334" and "2001:db8:85a3:0:0:8A2E:0370:7334" are valid IPv6 addresses, while "2001:0db8:85a3::8A2E:037j:7334" and "02001:0db8:85a3:0000:0000:8a2e:0370:7334" are invalid IPv6 addresses.

```
Example 1:

Input: queryIP = "172.16.254.1"
Output: "IPv4"
Explanation: This is a valid IPv4 address, return "IPv4".
Example 2:

Input: queryIP = "2001:0db8:85a3:0:0:8A2E:0370:7334"
Output: "IPv6"
Explanation: This is a valid IPv6 address, return "IPv6".
Example 3:

Input: queryIP = "256.256.256.256"
Output: "Neither"
Explanation: This is neither a IPv4 address nor a IPv6 address.
```

```c++
class Solution {
public:
    void split(string q, char delimeter, vector<string>& tokens) {
        istringstream is(q);
        string token;
        
        while (getline(is, token, delimeter)) {
            tokens.push_back(token);
        }
    }
    
    bool isValidIPv4(string q) {
        vector<string> tokens;
        split(q, '.', tokens);
        
        if (tokens.size() != 4) return false;
        
        for (auto token : tokens) {
            if (token.empty() or token.size() > 3 or (token.size() > 1 and token[0] == '0')) {
                return false;
            }
            
            for (char c : token) {
                if (!isdigit(c)) {
                    return false;
                }
            }
            
            if (stoi(token) > 255) {
                return false;
            }
        }

        return true;
    }
    
    bool isValidIPv6(string q) {
        vector<string> tokens;
        split(q, ':', tokens);
        
        if (tokens.size() != 8) return false;
        
        for (auto token : tokens) {
            if (token.size() < 1 or token.size() > 4) {
                return false;
            }
            
            for (char &c : token) {
                if (!isdigit(c) and (toupper(c) > 'F')) {
                    return false;
                }
            }
        }
        
        return true;
    }
    
    string validIPAddress(string q) {
        if (count(q.begin(), q.end(), '.') == 3) {
            if (isValidIPv4(q)) {
                return "IPv4";
            }
        } else if (count(q.begin(), q.end(), ':') == 7) {
            if (isValidIPv6(q)) {
                return "IPv6";
            }
        }
        
        return "Neither";
    }
};
```

### 68. Text Justification


Given an array of strings words and a width maxWidth, format the text such that each line has exactly maxWidth characters and is fully (left and right) justified.

You should pack your words in a greedy approach; that is, pack as many words as you can in each line. Pad extra spaces ' ' when necessary so that each line has exactly maxWidth characters.

Extra spaces between words should be distributed as evenly as possible. If the number of spaces on a line does not divide evenly between words, the empty slots on the left will be assigned more spaces than the slots on the right.

For the last line of text, it should be left-justified, and no extra space is inserted between words.

Note:

1. A word is defined as a character sequence consisting of non-space characters only.
2. Each word's length is guaranteed to be greater than 0 and not exceed maxWidth.
3. The input array words contains at least one word.
 

```
Example 1:

Input: words = ["This", "is", "an", "example", "of", "text", "justification."], maxWidth = 16
Output:
[
   "This    is    an",
   "example  of text",
   "justification.  "
]
```

```c++
class Solution {
public:
    vector<string> fullJustify(vector<string>& words, int maxWidth) {
        vector<string> ans;

        int i = 0;
        while (i < words.size()) {
            int lineLength = words[i].size();
            int j = i + 1;
            
            // Find the last word that can fit in the current line.
            while (j < words.size() && lineLength + words[j].size() + (j - i) <= maxWidth) {
                lineLength += words[j].size();
                j++;
            }
            
            int diff = maxWidth - lineLength;
            int gap = j - i - 1;
            
            string line = words[i];
            if (j == words.size() || gap == 0) {
                // If it's the last line or only one word in the line, left justify.
                for (int k = i + 1; k < j; k++) {
                    line += " " + words[k];
                }
                line += string(maxWidth - line.size(), ' ');
            } else {
                // Distribute spaces evenly between words.
                int spaces = diff / gap;
                int extraSpaces = diff % gap;
                for (int k = i + 1; k < j; k++) {
                    int spacesToAdd = spaces + (extraSpaces-- > 0 ? 1 : 0);
                    line += string(spacesToAdd, ' ') + words[k];
                }
            }
            
            ans.push_back(line);
            i = j;
        }

        return ans;
    }
};
```


### Print 1 2 .. 9 10 9 .. 2 1

```c++
    int flag = 1;
    for (int i = 1; i <= n; i += flag) {
        if (i == n) {
            flag = -1;
        }
        cout << i << " ";
    }
    cout << endl;
```

### 394. Decode String

Given an encoded string, return its decoded string.

The encoding rule is: k[encoded_string], where the encoded_string inside the square brackets is being repeated exactly k times. Note that k is guaranteed to be a positive integer.

You may assume that the input string is always valid; there are no extra white spaces, square brackets are well-formed, etc. Furthermore, you may assume that the original data does not contain any digits and that digits are only for those repeat numbers, k. For example, there will not be input like 3a or 2[4].

The test cases are generated so that the length of the output will never exceed 105.

```
Example 1:

Input: s = "3[a]2[bc]"
Output: "aaabcbc"
Example 2:

Input: s = "3[a2[c]]"
Output: "accaccacc"
Example 3:

Input: s = "2[abc]3[cd]ef"
Output: "abcabccdcdcdef"
```

```c++
class Solution {
public:
    string decodeString(string s) {
        stack<string> st;
        
        for (char c : s) {
            if (c == ']') {
                string sub = "";
                while (st.top()[0] != '[') {
                    sub = st.top() + sub;
                    st.pop();
                }
                st.pop();

                string num = "";
                while (!st.empty() and isdigit(st.top()[0])) {
                    num = st.top() + num;
                    st.pop();
                }
                
                int n = stoi(num);
                string temp = sub;

                while (n != 1) {
                    sub += temp;
                    n--;
                }
                st.push(sub);
            } else {
                string helper = "";
                helper += c;
                
                st.push(helper);
            }
        }
        string ans = "";
        while (!st.empty()) {
            ans = st.top() + ans;
            st.pop();
        }
        
        return ans;
    }
};
```