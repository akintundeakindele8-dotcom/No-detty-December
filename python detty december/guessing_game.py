correct_answer = 67
guessed_number = int(input("Guess a number: "))
while guessed_number  != correct_answer:
	if guessed_number  < 60:
		print("You are too low")
	elif guessed_number  > 67:
		print("You are too high")
	elif guessed_number  >= 60 and guessed_number  < 67:
		print("You are almost there")

	guessed_number = int(input("Guess a number: "))
			
		
if guessed_number  == guessed_number :
	print("We have a winner!!!");
		