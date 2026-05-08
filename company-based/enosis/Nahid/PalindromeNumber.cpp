#include <bits/stdc++.h>
using namespace std;

// to_string()
bool isPalindrome(int n) {
    string s = to_string(n);

    int left = 0;
    int right = s.size() - 1;
    while (left < right) {
        if (s[left] != s[right]) {
            return false;
        }
        left++;
        right--;
    }

    return true;
}


// from original number convert to reverse number
bool isPalindrome2(int n) {
    int originalNumber = n;
    int reverseNumber = 0;

    while (n) {
        reverseNumber = reverseNumber * 10 + (n % 10);
        n /= 10;
    }

    return originalNumber == reverseNumber;
}

int main() {
    int n = 12321;
    cout << (isPalindrome(n) ? "True" : "False") << endl;    
    cout << (isPalindrome2(n) ? "True" : "False") << endl;    
}