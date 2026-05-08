print(None == None)  # True
print(None is None)  # True

# but
print([] == None)  # False


# No return means None is return

def print_hello():
    print("Hello")


ret = print_hello()
print(ret)


# use None with function arguments default value


def print_x(x=None):
    if x:
        return x * x
    else:
        return 0


print(print_x())
print(print_x(10))
