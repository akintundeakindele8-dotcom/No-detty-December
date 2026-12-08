def sum_of_multiple_of_5(number):
	sum = 0
	for numbers in range(number, 101):
		if numbers % 5 == 0:
			sum += numbers
			print(f"{numbers}")
			
	return sum
print(sum_of_multiple_of_5(1))
