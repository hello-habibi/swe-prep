def double_it(x):
    return 2 * x


print(double_it(10))
ret = double_it(100)
print(ret)


def make_sum(x, y):
    z = x + y
    print(z)


make_sum(5, 10)


# print(z)  # z is not defined


# multiple arguments
# single asteriks - tuple
def make_sum(*args):
    print(type(args))
    sum_ini = 0

    for num in args:  # Here, args is like a Tuple which is (10, 20, 30, 40)
        sum_ini += num

    return sum_ini


print(make_sum(10, 20, 30, 40))


def print_dict(**kwargs):
    print(kwargs)
    for key, value in kwargs.items():
        print(key, value)


print_dict(a=2, b=3, c=4)


# all in one
def print_all(a, *args, **kwargs):
    print(a)
    print(args)
    print(kwargs)


print_all(10, 20, 30, 50, b=5, c=10)


# প্যারামিটার ও আর্গুমেন্ট
# যখন একটি ফাংশনকে ডিফাইন করা হয় তখন এর ভ্যারিয়েবল গুলোকে প্যারামিটার বলা হয়। আর যখন একটি ফাংশনকে কল করা হয়
# তখন সেই ফাংশনের প্যারামিটার হিসেবে যে ভ্যালু পাঠানো হয় তাকে আর্গুমেন্ট বলা হয়।
