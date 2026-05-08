# Example - 0
print(1)
assert 2 + 2 == 4
print(2)
assert 1 + 1 == 3


# below all the code is unreachable


# print(3) # unreachable code


# Example - 1
def add(a, b):
    return a + b


print(1)
assert 2 + 2 == 4
print(2)
assert add(1, 1) == 3
print(3)
