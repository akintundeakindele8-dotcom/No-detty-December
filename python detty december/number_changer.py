def numberChanger(number):
	for index in range(len(number)):
		if number[index] % 2 == 0:
			number[index] = True
		else:
			number[index] = False
	return number
number = [3, 2, 4, 5, 6, 7, 8]

print([numberChanger(number)])
