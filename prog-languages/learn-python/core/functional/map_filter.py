# map(normal_func, iterable)
numbers = [1, 2, 3, 4, 5]
print(list(map(lambda x: x ** 2, numbers)))

out = (map(lambda x: x ** 2, numbers))
print(type(out))  # map class
print(list(out))
# print(tuple(out))
# print(dict(out))  # error


# filter(predictor, iterable)
print(filter(lambda x: x % 2 == 0, numbers))
print(list(filter(lambda x: x % 2 == 0, numbers)))
