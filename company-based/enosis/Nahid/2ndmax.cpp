/* Needed to find the 2nd max element of an array in one loop for one of the problems */

#include <bits/stdc++.h>
using namespace std;

int main() {
    vector<int> nums = {1, 2, 3, 41, 32, 5, 6, 2, 232, 1, 2};

    int largest = nums[0];
    int second_largest = INT_MIN;

    /*
        দ্বিতীয় সর্বোচ্চ বের করার জন্য আমরা প্রথমে ধরে নিবো আমাদের প্রথম নম্বরটি হায়েস্ট নম্বর।
        এর পর আমরা দ্বিতীয় ইনডেক্স থেকে সার্চ করা শুরু করবো।

        এখন দ্বিতীয় ইনডেক্স এর ভ্যালু যদি আগের থেকে বড় হয় তাহলে আমরা বলতে পারি,
        নতুন নম্বরটি সর্বোচ্চ এবং আগের ম্যাক্সিমাম টি দ্বিতীয় সর্বোচ্চ।

        if (nums[i] > largest) {
            second_largest = largest;
            largest = nums[i]
        }

        এর পর যদি এমন হয়, nums[i] > largest থেকে বড় নয়, তাহলে কিন্তু এমন হতে পারে যে সেইটা largest থেকে
        বড় না হলেও second_largest থেকে বড় হতে পারে। এই সাথে আমাদের এইটা খেয়াল করতে হবে যে সেই নম্বরটি
        largest নম্বর এর সমান কিনা। যদি সমান হয় তাহলে আমাদের আর second_largest আপডেট করার দরকার নেই।

        else if (nums[i] > second_largest and nums[i] != largest) {
            second_largest = nums[i];
        }
    */

    for (int i = 1; i < nums.size(); i++) {
        if (nums[i] > largest) {
            second_largest = largest;
            largest = nums[i];
        } else if (nums[i] > second_largest and nums[i] != largest) {
            second_largest = nums[i];
        }
    }

    cout << second_largest << endl;
}