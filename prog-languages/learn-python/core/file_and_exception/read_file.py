# এভাবে পুরো কন্টেন্ট একসাথে না পড়ে বাইট হিসেবেও পড়া যায়। read মেথডের আর্গুমেন্ট
# হিসেবে কত বাইট পড়তে চাই সেটা পাঠিয়ে দেয়া যায়। উপরের প্রোগ্রামের একটু মডিফায়েড ভার্সন দেখি


# Example - 0
file_to_work = open("in.txt", "r")

just_one_character = file_to_work.read(1)
print(just_one_character)

remaining_four_characters = file_to_work.read(4)
print(remaining_four_characters)

rest_of_the_file = file_to_work.read()
print(rest_of_the_file)

file_to_work.close()

# Example - 1
file_to_work = open("in.txt", "r")
print(file_to_work.read())
file_to_work.close()

# Example - 2
file_to_work = open("in.txt", "r")
print(file_to_work.readlines())
file_to_work.close()
