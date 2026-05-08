#include <iostream>
#include <vector>

using namespace std;

class Solution {
   public:
    vector<string> fullJustify(vector<string>& words, int maxWidth) {
        vector<string> justifiedText;

        int i, j, k = 0;
        for (i = 0; i < words.size();) {
            int lineLength = words[i].size();

            j = i + 1;
            while (j < words.size()) {
                if (lineLength + words[j].size() + (j - i) > maxWidth) {
                    break;
                }
                lineLength += words[j++].size();
            }

            int diff = maxWidth - lineLength;
            int gap = j - i - 1;

            int spaces = 0, extraSpaces = 0;
            if (gap > 0) {
                spaces = diff / gap;
                extraSpaces = diff % gap;
            }

            string line = "";
            while (k < j) {
                if (j == words.size()) {
                    // for last line: only left justified
                    line += words[k++];
                    while (k < j) {
                        line += " " + words[k++];
                    }

                    if (maxWidth - line.size() > 0) {
                        line += string(maxWidth - line.size(), ' ');
                    }
                } else {
                    // evenly spaced
                    while (k < j) {
                        line += words[k++];
                        if (k == j) {
                            if (maxWidth - line.size() > 0) {
                                line += string(maxWidth - line.size(), ' ');
                            }
                            continue;
                        }

                        if (extraSpaces) {
                            line += string(spaces + 1, ' ');
                            extraSpaces--;
                        } else {
                            line += string(spaces, ' ');
                        }
                    }
                }
            }
            justifiedText.push_back(line);
            i = k = j;
        }

        return justifiedText;
    }
};

int main() {
    Solution solution;
    vector<string> words = {"This", "is", "an", "example", "of", "full", "justification."};
    int maxWidth = 16;

    vector<string> justifiedText = solution.fullJustify(words, maxWidth);

    for (const string& line : justifiedText) {
        cout << line << endl;
    }

    return 0;
}
