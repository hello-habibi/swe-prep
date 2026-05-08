def add_five(x):
    return x + 5


def make_twice(func, arg):
    return func(func(arg))


print(make_twice(add_five, 10))


# >>> def my_pure_function(a,b):
# ...     c = (2 * a) + (2 * b)
# ...     return c
# ...
# >>> my_pure_function(5,10)
# 30


# >>> my_list = []
# >>> def my_impure_function(arg):
# ...     my_list.append(arg)
# ...
# >>> my_impure_function(10)
# >>> print(my_list)
# [10]
