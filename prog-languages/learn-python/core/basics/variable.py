name = 'Nahid'
print(name)
print(type(name))
print(id(name))
id_1 = id(name)

name = 'Nahid'
print(name)
print(type(name))
print(id(name))
id_2 = id(name)

print(id_2 == id_1)

name = 'Nahid Hassan'
id_3 = id(name)
print(id_1 == id_3)

year = input("Year: ")
print(year)
print(type(year))  # str
