def second_largest_number(number):
	number.sort()
	return number[-2]
number = [2, 3, 8, 7, 1, 6]

print(second_largest_number(number))