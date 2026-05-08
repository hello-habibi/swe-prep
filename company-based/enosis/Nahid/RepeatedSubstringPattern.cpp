class Solution {
public:
    bool repeatedSubstringPattern(string s) {
        int n = s.size();
        /*
            abcabcabcabc
            str1 = abcabc, n / 2;
            then str1 + str1 == s then true;
            else again divide
            abc
            then str1 + str1 + str1 + str1 == s then return true;

            koto bar concat korte hobe ta holo n / i er soman
        */
        for (int i = n / 2; i >= 1; i--) {
            if (n % i  == 0) {
                string str1 = s.substr(0, i);
                int repeat = n / i;
                
                string newstr = "";
                for (int i = 0; i < repeat; i++) {
                    newstr += str1;
                }
                
                if (newstr == s) return true;
            }
        }
        
        return false;
    }
};