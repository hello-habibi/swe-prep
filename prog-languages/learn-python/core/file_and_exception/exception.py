import sys

# Exception is the base class of all class
# Example - 1
try:
    a = 100
    b = int(input("Enter a number except zero: "))

    print(a / b)
except ZeroDivisionError:
    print("You entered zero, which is not permitted!")

print("This statement also execute")

# Example - 2
try:
    variable = 10
    print(variable + "hello")
    print(variable / 2)
except ZeroDivisionError:
    print("Divided by zero")
except (ValueError, TypeError):
    print("Type or value error occurred")

# Example - 3
try:
    print("Hello")
    print(1 / 0)
except ZeroDivisionError:
    # sys.exit(0)
    print("Divided by zero")
finally:
    print("This code will run no matter what")
