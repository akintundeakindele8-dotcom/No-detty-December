def numberOfPetal(number1, number2):
	if number1 % 2 == 0 and number2 % 2 != 0 or number2 % 2 == 0 and number1 % 2 != 0:
		return True
	
	return False
		
	
	
def printSummary(result):
	print("There is", result, "love between them" )
	
		
number1 = int(input("Enter your number of petals: "))

number2 = int(input("Enter her number of petals: "))
	
printSummary(numberOfPetal(number1, number2));
