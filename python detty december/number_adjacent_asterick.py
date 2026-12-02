number = 0
while number != 22:
	number = int(input("Enter a number between 1 - 15 or enter 22 to quit inputting: "))	
	if number >= 1 and number <= 15:					
		print("", number)
		for star in range(1, number+1):
			print("*", end="");
				
					
				