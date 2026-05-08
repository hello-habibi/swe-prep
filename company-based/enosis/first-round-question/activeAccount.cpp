/*
Given a 2D vector, each row contains
[operation, id, time]
operation = 1 (create account), 2 (update account)

[1,2,5]  ==> create account id => 2, deactivate in 5 days
[2,2,7]  ==> update account id => 2, now deactivate in 5 + 7  => 12'th days
[1,3,10] ==> create account id => 3, deactivate in 10th days
[2,5,6]  ==> create account id => 5, deactivate in 6th days   => 6'th days
[2,3,5]  ==> update account id => 3, deactivate in 10 + 5     => 15'th days

maxValue = 10;
Question is, how many active account in time 10; Answer(id:2 and id:3) > total -> 2 accounts
*/

#include <bits/stdc++.h>
using namespace std;

int main() {
    vector<vector<int>> record = {
        {1, 2, 5},
        {2, 2, 7},
        {1, 3, 10},
        {2, 5, 6},
        {2, 3, 5},
        {2, 5, 4},
        {1, 4, 6}};

    map<int, int> mp;
    int mx = INT_MIN;

    for (int i = 0; i < record.size(); i++) {
        mx = max(mx, record[i][2]);

        if (record[i][0] == 1) {
            mp[record[i][1]] = record[i][2];
        } else {
            mp[record[i][1]] += record[i][2];
        }
    }

    int activeCounter = 0;
    for (auto it : mp) {
        if (it.second >= mx) {
            activeCounter++;
        }
    }

    cout << activeCounter << endl;
}