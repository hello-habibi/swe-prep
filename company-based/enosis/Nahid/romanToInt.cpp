class Solution {
public:
    int romanToInt(string s) {
        int total = 0;
        
        map<char, int> mp;
        
        mp['I'] = 1;
        mp['V'] = 5;
        mp['X'] = 10;
        mp['L'] = 50;
        mp['C'] = 100;
        mp['D'] = 500;
        mp['M'] = 1000;
        
        for (int i = s.size() - 1; i >= 0; i--) {
            if (i != 0 and mp[s[i]] > mp[s[i-1]]) {
                total += mp[s[i]] - mp[s[i-1]];
                i--;
            } else {
                total += mp[s[i]];
            }
        }
        
        return total;
    }
};