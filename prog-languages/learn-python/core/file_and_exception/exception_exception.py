# try:
#     print(1)
#     print(10 / 0)
# except ZeroDivisionError:
#     print(unknown_var)
# finally:
#     print("This is executed last")

# syntax error
# try:
#     print(10 / 0)

try:
    print(10 / 0)
except ZeroDivisionError:
    print("divided by zero..")
finally:
    print("Finally block...")
