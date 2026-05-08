/*
    Convert a string into a palindrome making least possible change.
*/
#include <bits/stdc++.h>
using namespace std;

int changesNeedToMakePalindrome(string &s) {
    int left = 0; 
    int right = s.size() - 1;

    int changeCounter = 0;
    while (left < right) {
        if (s[left] != s[right]) {
            changeCounter++;
            s[left] = s[right] = min(s[left], s[right]);
        }
        left++;
        right--;
    }

    return changeCounter;
}

int main() {
    string text = "abc";
    cout << changesNeedToMakePalindrome(text) << endl;
    cout << text << endl;
}