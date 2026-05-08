class Solution {
public:
    int canCompleteCircuit(vector<int>& gas, vector<int>& cost) {
        int state = 0, total = 0;
        int tgas = 0;
        int tcost = 0;
        
        for (int i = 0; i< gas.size(); i++) {
            total += gas[i] - cost[i];
            
            tgas += gas[i];
            tcost += cost[i];
            
            if (total < 0) {
                total = 0;
                state = i + 1;
            }
        }
        
        if (tgas < tcost) return -1;
        return state;
    }
};