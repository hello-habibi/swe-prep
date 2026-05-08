def my_function(func, arg):
    return func(arg)


print(my_function(lambda x: x ** 2, 10))

print((lambda x, y: x + y)(4, 5))

# print("Nuhil") লিখে যেভাবে একটি String ভ্যালুকে কোথাও স্টোর করা ছাড়াই তৈরি এবং প্রিন্ট করা সম্ভব হল,
# সেভাবেই উপরের উদাহরণে x+2y নিয়ে কাজ করা ফাংশনকে তৈরি এবং কল করা দুটোই সম্ভব হল কোথাও ষ্টোর (def) করা ছাড়াই।
