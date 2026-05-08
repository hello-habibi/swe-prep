words = ["Hello", "world", "!"]
print(words[0])
print(words[1])
print(words[2])

number = 1
my_numbers = [number, 2, 3]

things = ["Numbers", 0, my_numbers, 4.56]

print(things[0])
print(things[1])
print(things[2])
print(things[2][2])

# +
numbers = [1, 2, 3]
print(numbers + [4, 5, 6])

# in
fruits = ["apple", "orange", "pineapple", "grape"]

print("orange" in fruits)
print("rice" in fruits)
print("apple" in fruits)

fruits = ["apple", "orange", "pineapple", "grape"]

print("orange" in fruits)
print("rice" in fruits)
print("apple" in fruits)

## methods
## append(object)

numbers = [1, 2]
print(numbers)
numbers.append(3)
print(numbers)

## insert(index, object)
numbers.insert(2, 2)
print(numbers)

# index(object)
print(numbers.index(2))
print(numbers.index(2, 2))
# print(numbers.index(4)) # ValueError

# count(object)
# len()
# max()
# min()
print(max(numbers))
print(len(numbers))
print(min(numbers))
print(numbers.count(2))

# range()
r = range(10)  # [0...9]
print(r)
print(list(r))

print(list(range(4, 10)))
print(list(range(4, 10, 2)))
