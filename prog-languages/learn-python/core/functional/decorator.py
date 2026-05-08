def my_decorator(func):
    def decorate():
        print("-" * 10)
        func()
        print("-" * 10)

    return decorate


@my_decorator
def print_raw():
    print("Clear Text")


print_raw()

# decorated_function = my_decorator(print_raw)
# decorated_function()
#
# print_raw = my_decorator(print_raw)
# print_raw()
