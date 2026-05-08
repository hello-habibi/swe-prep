#include <bits/stdc++.h>
using namespace std;

int main() {
    int base_limit = 5;

    for (int i = 1; i <= base_limit; i++) {
        for (int k = 1; k <= base_limit - i; k++) {
            cout << " ";
        }
        for (int k = 1; k <= 2 * i - 1; k++) {
            cout << k;
        }
        cout << endl;
    }
}