def negative number(number):
	negative_counter = 0
	for index in number(len(number)):
		if len(number) < 0:
			negative_counter += 1
	return negative_counter


number = [2, -8, 4, -9, 5]

print(negative number(number))


