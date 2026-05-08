file_to_work = open("in.txt", 'r')
# print(file_to_work.readlines())

# w - write mode
# r - read mode
# a - append mode
# wb - if not text file, binary write mode

# print(file_to_work.read())
contents = file_to_work.read()
print(type(contents))
print(contents.split('\n'))
file_to_work.close()
