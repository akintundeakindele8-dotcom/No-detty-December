number = int(input("Enter a number:"))
counter = 0
				
for count in range(1, number +1):
	if number % count == 0:
		counter += 1

if counter == 2:
	print("It is a prime number")		

				
else:
	print("It is not a prime number")	
	
for count_2 in range(1, number+1):
 	counter = 0
for count_3 in range(1, count_2 +1):
		
		if count_2 % count_3 == 0:
			counter += 1
if counter == 2:
	print(f"{count_3}")