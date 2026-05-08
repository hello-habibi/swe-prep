#include <bits/stdc++.h>
using namespace std;

void print(int n) {
    int flag = 1;
    for (int i = 1; i > 0; i += flag) {
        cout << i << " ";

        if (i == n) flag = -1;
    } cout << endl;
}

int main() {
    print(20);
}