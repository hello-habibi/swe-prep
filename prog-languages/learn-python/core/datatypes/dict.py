# এখন পর্যন্ত আমাদের আলোচিত অবজেক্ট গুলোর মধ্যে লিস্ট এবং ডিকশনারি হচ্ছে Mutable টাইপের

my_marks = {"Bengali": 80, "English": 85, "Math": 90}
empty_dict = {}
print(my_marks)
print(empty_dict)

# কি - ভ্যালুর নিয়ম
# ডিকশনারির মধ্যে যেকোনো টাইপের অবজেক্ট বা এলিমেন্টকেই স্টোর করা যায় শুধু মাত্র এর key গুলো হতে
# হবে Immutable (অপরিবর্তনীয়) টাইপের যেমন নিচের মত করে একটি ডিকশনারি তৈরি করা যেতে পারে -
my_marks = {"Bengali": [30, 35, 32], "English": [45, 52, 33], "Math": [60, 74, 58]}

# Access
# not listed keys
# print(my_marks['Bangali'])  # error

# error: TypeError: unhashable type: 'list'
# my_marks1 = {[30, 35, 32] : "Bengali", [45, 52, 33] : "English", [60, 74, 58] : "Math"}
# print(my_marks1)

for key, value in my_marks.items():
    print(key, value)

print(my_marks.keys())
print(my_marks.values())

# update value
my_nums = {1: 1, 2: 4, 3: 9, 4: "What?"}
print(my_nums)
my_nums[4] = 16
print(my_nums)

my_nums[5] = 50
print(my_nums)

# search keys
nums = {1: "one", 2: "two", 3: "three", }

print(1 in nums)
print("three" in nums)
print(4 not in nums)

# get(key)
my_nums = {1: 1, 2: 4, 3: 9, 4: 16}
print(my_nums.get(5))

my_nums = {1: 1, 2: 4, 3: 9, 4: 16}
print(my_nums.get(5, "5 not in my numbers!"))
