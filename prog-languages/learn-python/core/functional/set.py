# সেটের কিছু গুরুত্বপূর্ণ বৈশিষ্ট্য
# সেটের এলিমেন্ট গুলোর কোন ক্রম নেই অর্থাৎ এদেরকে ইন্ডেক্সিং করা যায় না
# একটি সেটে একই এলিমেন্ট একাধিক বার থাকতে পারে না
# একটি এলিমেন্ট কোন একটি সেটের অংশ কিনা সেটা খুব দ্রুত চেক করা যায়, লিস্ট এর তুলনায়

# Has some duplicate elements such as 1
nums = {1, 2, 1, 3, 1, 4, 5, 6}
print(nums)

# To add an element to the set
nums.add(-7)

# To remove an element to the set
nums.remove(3)
print(nums)

first = {1, 2, 3, 4, 5, 6}
second = {4, 5, 6, 7, 8, 9}

# ইউনিয়ন = |
# ইন্টারসেকশন = &
# ডিফারেন্স = -
# সিমেট্রিক ডিফারেন্স = ^

print(first | second)  # {1, 2, 3, 4, 5, 6, 7, 8, 9}
print(first & second)  # {4, 5, 6}
print(first - second)  # {1, 2, 3}
print(second - first)  # {8, 9, 7}
print(first ^ second)  # {1, 2, 3, 7, 8, 9}
