# while
i = 0
while i < 10:
    j = 0
    while j < 10:
        print(j, end="")
        j += 1
        if i == j:
            break
    i += 1
    print()

fruits = ["Apple", "Orange", "Pineapple", "Grape"]
# Let's make juice with these fruits

start_index = 0
max_index = len(fruits) - 1

while start_index <= max_index:  # Work until this condition is True
    fruit = fruits[start_index]
    print(fruit + " Juice!")

    start_index = start_index + 1

# for
fruits = ["Apple", "Orange", "Pineapple", "Grape"]
# Let's make juice with these fruits

for fruit in fruits:
    print(fruit + " Juice!")

# start with 5 and ends with 15 and step size 3
for i in range(5, 15, 3):
    print(i)

# start with 10
# end with 0
# step size -2
for i in range(10, 0, -2):
    print(i)
