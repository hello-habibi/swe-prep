// valid ip4: 172.16.254.1
// valid ip6: 2001:0db8:85a3:0:0:8A2E:0370:7334

#include <bits/stdc++.h>
using namespace std;

vector<string> split(string s, char delimeter) {
    vector<string> tokens;
    istringstream tokenStream(s);

    string token;
    while(getline(tokenStream, token, delimeter)) {
        tokens.push_back(token);
    }

    return tokens;
}

bool isValidIPV4(string s) {
    vector<string> tokens = split(s, '.');

    if (tokens.size() != 4) return false;
    
    for (string token : tokens) {
        if (token.empty() or token.size() > 3 or (token.size() > 1 and token[0] == '0')) {
            return false;
        }

        for (char &c : token) {
            if (!isdigit(c)) {
                return false;
            }
        }

        if (stoi(token) > 255) {
            return false;
        }
    }

    return true;
}

bool isValidIPV6(string s) {
    vector<string> tokens = split(s, ':');
    
    if (tokens.size() != 8) return false;

    for (string token : tokens) {
        if (token.empty() or token.size() > 4) return false;

        for (char &c : token) {
            if (!isdigit(c) and toupper(c) > 'F') {
                return false;
            }
        }
    }

    return true;
}

int main() {
    string ipv4 = "172.16.254.1";
    string ipv6 = "2001:0db8:85a3:0:0:8A2E:0370:7334";    

    string query = ipv6;
    if (count(query.begin(), query.end(), '.') == 3) {
        cout << isValidIPV4(query) << endl;
    } else if (count(query.begin(), query.end(), ':') == 7) {
        cout << isValidIPV6(query) << endl;
    } else {
        cout << "False" << endl;
    }
}