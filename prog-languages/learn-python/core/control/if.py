a = 5

if a == 10:
    print("a is 10")
elif a > 10:
    print("a is greater than 10")
else:
    if a == 5:
        print("a is five")
    print("a is less than 10")


# ternary
status = 1
# __true__ if condition else __false__
msg = "Logout" if status == 1 else "Login"
print(msg)


for i in range(5):
    print(i)
else:
    print("Done")

