#include <iostream>
#include <string>
#include <algorithm>

int makePalindrome(std::string& str) {
    int changes = 0;
    int n = str.length();

    for (int i = 0; i < n / 2; ++i) {
        int j = n - i - 1;
        if (str[i] != str[j]) {
            ++changes;
            str[i] = str[j] = std::min(str[i], str[j]);
        }
    }

    return changes;
}

int main() {
    std::string input;
    std::cout << "Enter a string: ";
    std::cin >> input;

    std::string palindrome = input;
    int changes = makePalindrome(palindrome);

    std::cout << "Palindrome: " << palindrome << std::endl;
    std::cout << "Minimum changes: " << changes << std::endl;

    return 0;
}
