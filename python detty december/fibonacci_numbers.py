previousnumber = 0
beforePreviousNumber = 1
while beforePreviousNumber < 100:
	print(beforePreviousNumber)
	fibonacciNumber = previousnumber + beforePreviousNumber
	previousnumber = beforePreviousNumber
	beforePreviousNumber = fibonacciNumber

