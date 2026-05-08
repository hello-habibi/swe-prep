#include <bits/stdc++.h>
using namespace std;

char firstNonRepeatingCharacter(const string& str) {
    unordered_map<char, int> charFrequency;

    // Count the frequency of each character
    for (char c : str) {
        charFrequency[c]++;
    }

    // Find the first non-repeating character
    for (char c : str) {
        if (charFrequency[c] == 1) {
            return c;
        }
    }

    // If no non-repeating character is found, return a default value (e.g., '\0')
    return '\0';
}

int main() {
    string str;

    cout << "Enter a string: ";
    cin >> str;

    char result = firstNonRepeatingCharacter(str);

    if (result != '\0') {
        cout << "The first non-repeating character is: " << result << endl;
    } else {
        cout << "No non-repeating character found in the string." << endl;
    }

    return 0;
}
