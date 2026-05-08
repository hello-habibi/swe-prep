# পাইথনে যে কোন সেনটেন্সকেই স্ট্রিং হিসেবে ব্যবহার করা যায় সিঙ্গেল(' '), ডাবল(" ") কিংবা ট্রিপল(""" """) কোটেশন এর
# মাধ্যমে

print("We love Python3")
print('We love Python3')
print("""We love Python3""")

print("It's")
print('It\'s')  # use slash

print("This line is separated by \nnew line character")

#### string methods/functions ###
# concatenation
print("App" + "le")
print("1" + "2" + "3")
# print(1 + "2")  # error

# repetition
print("Hello 3 times," * 3)
print(4 * '2')
print('2' * 4)

# print('2' * '2') error

## format()
msg = "My self score on PHP: {0}, Python: {1}, Java: {2}, Swift: {3}".format(6, 6.5, 5, 6)
print(msg)

msg = "My self score on PHP: {3}, Python: {2}, Java: {0}, Swift: {1}".format(6, 6.5, 5, 6)
print(msg)

## join()
print(",".join(["Apple", "Banana", "Pineapple"]))

## replace(old,new)
print("Hello ME".replace("ME", "world"))

# startswith(prefix)
print("Hello".startswith("He"))
print("Hello".startswith("he"))
# endswith(suffix)
print("Hello".endswith("lo"))
print("Hello".endswith("ol"))
# split(delimiter)
print("hey,no.li,pe".split(','))
# upper()
print('lower'.upper())
# lower()
print('UPPER'.lower())

print(dir(str))

# lstrip()
print("   hello".lstrip())  # 'hello'
# rstrip()
print("hello   ".rstrip())  # 'hello'
# strip()
print("  hello   ".strip())  # 'hello'
# title()
print("the name of".title())  # 'The Name Of"
# istitle()
print('The Name Of'.istitle())  # True
print('The Name of'.istitle())  # False
# swapcase()
print('The Name Of'.swapcase())  # True
# zfill()
# translate()
# istitle()
# issapce()
# isprintable()
# isdigit()
# islower()
# isupper()
# isidentifier()
# isdecimal()
# ljust
# just
# rjust
# partition
# isalnum()
# isalpha()
# index()
# find()
# encode()
# count()
print('the the the the who who'.count('the'))  # 4
print('the the the the who who'.count('who'))  # 2
# center()
print(" hello world".center(30))
print(" hello world".center(30, '@'))
