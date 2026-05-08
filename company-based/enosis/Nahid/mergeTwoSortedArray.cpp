#include <bits/stdc++.h>
using namespace std;

int main() {
    vector<int> a = {1, 2, 3, 4, 5};
    vector<int> b = {3, 4, 7, 9};

    vector<int> merge;
    int i = 0, j = 0;
    int m = a.size(), n = b.size();

    while (i < m and j < n) {
        if (a[i] < b[j]) {
            merge.push_back(a[i++]);
        } else {
            merge.push_back(b[j++]);
        }
    }

    while (i < m) {
        merge.push_back(a[i++]);
    }

    while (j < n) {
        merge.push_back(b[j++]);
    }

    for (int i = 0; i < merge.size(); i++) {
        cout << merge[i] << " ";
    } cout << endl;
}