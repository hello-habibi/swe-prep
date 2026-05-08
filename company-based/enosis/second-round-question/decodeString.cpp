#include <iostream>
#include <stack>
#include <string>

using namespace std;

class Solution {
   public:
    string decodeString(string s) {
        stack<string> st;

        for (char &c : s) {
            if (c == ']') {
                string tmp = "";
                while (st.top() != "[") {
                    tmp = st.top() + tmp;
                    st.pop();
                }
                st.pop();

                string num = "";
                while (!st.empty() && isdigit(st.top()[0])) {
                    num = st.top() + num;
                    st.pop();
                }

                int n = stoi(num);
                num = tmp;

                while (n > 1) {
                    tmp += num;
                    n--;
                }

                st.push(tmp);
            } else {
                string help = "";
                help += c;
                st.push(help);
            }
        }

        string decode = "";
        while (!st.empty()) {
            decode = st.top() + decode;
            st.pop();
        }

        return decode;
    }
};

int main() {
    Solution solution;

    string encoded = "3[a2[c]]";
    string decoded = solution.decodeString(encoded);

    cout << "Encoded: " << encoded << endl;
    cout << "Decoded: " << decoded << endl;

    return 0;
}
