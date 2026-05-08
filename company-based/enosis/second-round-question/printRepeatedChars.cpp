#include <bits/stdc++.h>
using namespace std;

void findAndPrintRepeatedChars1(string& text) {
    // using set
    unordered_set<char> seen;
    unordered_set<char> repeatedChars;

    for (char &c : text) {
        if (seen.find(c) != seen.end()) {
            repeatedChars.insert(c);
        } else {
            seen.insert(c);
        }
    }

    if (!repeatedChars.empty()) {
        for (char c : repeatedChars) {
            cout << c;
        }
        cout << endl;
    }
}

void findAndPrintRepeatedChars2(string text) {
    // frequency counting
    unordered_map<char, int> freqChars;

    for (char &c : text) {
        freqChars[c]++;
    }

    for (auto it : freqChars) {
        if (it.second > 1) {
            cout << it.first;
        }
    }
    cout << endl;
}

void findAndPrintRepeatedChars3(string text) {
    // using sorting
    sort(text.begin(), text.end());
    for (int i = 1; i < text.size(); i++) {
        if (text[i] == text[i-1]) {
            cout << text[i];
            i++;
            while (text[i] == text[i-1]) i++;
        }
    }
    cout << endl;
}

int main() {
    string text = "hello worlddh";
    findAndPrintRepeatedChars1(text);
    findAndPrintRepeatedChars2(text);
    findAndPrintRepeatedChars3(text);
}

