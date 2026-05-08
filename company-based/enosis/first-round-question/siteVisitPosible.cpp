#include <bits/stdc++.h>
using namespace std;

int main() {
    vector<string> sites = {
        "A", "A", "A", "B", "A", "B", "A", "A", "C", "B"};

    map<string, int> mp1; // 3 sec - 2
    map<string, int> mp2; // 6 sec - 3

    for (int i = 0; i < sites.size(); i++) {
        mp1[sites[i]]++;
        mp2[sites[i]]++;
        // "A", "A", "A", "B", "A", "B", "A", "A", "C", "B"
        int three = 1;  // 1,2,3
        int six = 1;

        // window size 3
        if (i > 2) {
            mp1[sites[i - 3]]--;
            if (mp1[sites[i]] <= 2) {
                three = 2;
            } else {
                three = 3;
            }
        }

        // six size window
        if (i > 5) {
            mp2[sites[i - 5]]--;
            if (mp2[sites[i]] <= 3) {
                six = 2;
            } else {
                six = 3;
            }
        }

        cout << i + 1 << " " << sites[i] << " ";
        if (three == 1) {
            // a a a
            if (mp1[sites[i]] <= 2) {
                cout << "OK" << endl;
            } else {
                cout << "Not Okay" << endl;
            }
        } else {
            if (three == 2 and (six == 1 or six == 2)) {
                if (mp2[sites[i]] <= 3) {
                    cout << "Ok" << endl;
                } else {
                    cout << "Not Okay" << endl;
                }
            } else {
                cout << "Not Okay" << endl;
            }
        }
    }
}