/*
N = 4 no of elements

[1 7 4 5]   => number of items
[2 4 5 1]   => weight corresponding item (Unit Kg)

n = 10 number of items i can take...
In that case:
4 * 5 + 6 * 4 => 20 + 24 => 44
*/

#include <bits/stdc++.h>
using namespace std;

int main() {
    vector<int> weights = {2, 4, 5, 1};
    vector<int> items = {1, 7, 4, 5};
    int n = 20;  // total item i can take

    vector<pair<int, int>> records;
    for (int i = 0; i < items.size(); i++) {
        records.push_back(make_pair(weights[i], items[i]));
    }

    sort(records.begin(), records.end());

    int total = 0;
    for (int i = records.size() - 1; i >= 0; i--) {
        if (n > 0 and n - records[i].second >= 0) {
            total += (records[i].second * records[i].first);
            n -= records[i].second;
        } else if (n > 0) {
            total += (min(records[i].second, n) * records[i].first);
            n -= records[i].second;
            break;
        }
    }

    cout << total << endl;
}
