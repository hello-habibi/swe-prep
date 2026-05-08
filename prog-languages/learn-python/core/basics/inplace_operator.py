a = 10
print(id(a))  # 10781960

a = 10
print(id(a))  # 10781960

a += 10  # inplace operator (-=, *=, /=, ^=) etc...

print(id(a))  # 10781980
