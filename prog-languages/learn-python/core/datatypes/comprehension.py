num_list = [1, 2, 3, 4, 5, 6, 7, 8, 9, 10]

even_num_list = []
for num in num_list:
    if num % 2 == 0:
        even_num_list.append(num)

print(even_num_list)

even_num_list = [num for num in num_list if num % 2 == 0]
print(even_num_list)

# 2d
matrix_2d = [[1, 2, 3],
             [4, 5, 6]]

matrix_1d = [num ** 2 for row in matrix_2d for num in row]
print(matrix_1d)

# বাক্য থেকে Vowel দূর করা
vowels = 'aeiou'
sentence = 'I am awesome'
filtered_sentence = ''.join([letter for letter in sentence if letter not in vowels])

print(filtered_sentence)

# dictionary comprehension
fruit_ranking = [1, 2, 3]
fruit = ['Mango', 'Pineapple', 'Watermelon']
fruit_ranking_dict = {fruit_ranking[i]: fruit[i] for i in range(len(fruit_ranking))}

print(fruit_ranking_dict)
