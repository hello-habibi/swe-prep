#include <bits/stdc++.h>
using namespace std;

int main() {
    int n = 10;

    int flag = 1;
    for (int i = 1; i > 0; i += flag) {
        if (i >= n) flag = -1;
        cout << i << " ";
    }
    cout << endl;

    return 0;
}