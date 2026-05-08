class Solution {
public:
    int repeatedStringMatch(string a, string b) {
        string temp = a;
        while (a.size() < b.size()) a += temp;
        if (a.find(b) != string::npos) return a.size() / temp.size();
        a += temp;
        if (a.find(b) != string::npos) return a.size() / temp.size();
        return -1;
    }
};