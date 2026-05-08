#include <bits/stdc++.h>
using namespace std;

int main() {
    vector<int> a = {1,2,3,4,5};

    int n = 0;

    for (auto it : a) {
        n = n * 10 + it; 
    }

    cout << n << endl;
}