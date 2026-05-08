def my_generator():
    s = 5

    while s >= 1:
        yield s
        s -= 1


print(list(my_generator()))

for i in my_generator():
    print(i)


def even_generator(x):
    for i in range(x):
        if i % 2 == 0:
            yield i


print(list(even_generator(10)))
