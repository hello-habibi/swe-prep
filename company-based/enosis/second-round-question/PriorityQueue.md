# Priority Queue 

- [Priority Queue](#priority-queue)
    - [630. Course Schedule III](#630-course-schedule-iii)


### 630. Course Schedule III

There are n different online courses numbered from 1 to n. You are given an array courses where courses[i] = [durationi, lastDayi] indicate that the ith course should be taken continuously for durationi days and must be finished before or on lastDayi.

You will start on the 1st day and you cannot take two or more courses simultaneously.

Return the maximum number of courses that you can take.

```
Example 1:

Input: courses = [[100,200],[200,1300],[1000,1250],[2000,3200]]
Output: 3
Explanation: 
There are totally 4 courses, but you can take 3 courses at most:
First, take the 1st course, it costs 100 days so you will finish it on the 100th day, and ready to take the next course on the 101st day.
Second, take the 3rd course, it costs 1000 days so you will finish it on the 1100th day, and ready to take the next course on the 1101st day. 
Third, take the 2nd course, it costs 200 days so you will finish it on the 1300th day. 
The 4th course cannot be taken now, since you will finish it on the 3300th day, which exceeds the closed date.
```

**Explain**:

```text
[[100,200],[200,1300],[1000,1250],[2000,3200]] if we sort this array by lastDay
we found,

[[100,200],    sum = 100 <= 200 take
[1000,1250],   sum = 100 + 1000 = 1100 <= 1250 take
[200,1300],    sum = 1100 + 200 = 1300 <= 1300 take
[2000,3200]]   sum = 1300 + 2000 = 3300 ! <= 3200 don't take 
               sum -= 2000 and pop from queue
```

```c++
class Solution {
public:
    int scheduleCourse(vector<vector<int>>& courses) {
        sort(courses.begin(), courses.end(), [](vector<int> &a, vector<int> &b) {
            return a[1] < b[1]; // sort lastDay value or second index value
        });
          
        priority_queue<int> pq;
        
        int sum = 0;
        for (auto course : courses) {
            sum += course[0];   // add duration
            pq.push(course[0]);
            
            if (sum > course[1]) { // check it is possible to complete in time
                sum -= pq.top();
                pq.pop();
            }            
        }
        
        return pq.size();
    }
};
```