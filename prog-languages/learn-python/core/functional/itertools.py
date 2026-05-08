import itertools

# count
for i in itertools.count(10):
    if i >= 20:
        break
    print(i)

# accumulate
numbers = list(range(10))
print(list(itertools.accumulate(numbers)))

# takewhile
print(numbers)
out = itertools.takewhile(lambda x: x <= 6, numbers)
print(list(out))

# product
chars = ['A', 'B', 'C']
print(list(itertools.product(chars, range(3))))

# permutation
numbers = [3, 2, 1]
print(list(itertools.permutations(numbers)))

numbers = range(1, 4)
print(list(itertools.permutations(numbers)))
