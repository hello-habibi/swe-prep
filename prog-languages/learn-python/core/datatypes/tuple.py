# basics
roles = ("Admin", "Operator", "User")
# Or following line will create the same Tuple
# roles = "Admin", "Operator", "User"

print(roles[0])

# immutable
# roles[0] = "Something"

# একটি টাপলের মধ্যে ভ্যালু হিসেবে অন্য লিস্ট, ডিকশনারি বা টাপল থাকতে পারে। যেমন -
permissions = (("Admin", "Operator", "Customer"), ("Developer", "Tester"), [1, 2, 3], {"Stage": "Development"})

print(permissions[3]["Stage"])  # Development

# tuple unpacking
numbers = (1, 2, 3)
a, b, c = numbers
print(a)
print(b)
print(c)

a, b, *c, d = [1, 2, 3, 4, 5, 6, 7, 8, 9]
print(a)  # 1
print(b)  # 2
print(c)  # [3,4,5,6,7,8]
print(d)  # 9
