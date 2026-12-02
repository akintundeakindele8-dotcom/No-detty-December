
balance = 1000
while True:
	
	print("	====================Welcome to NBS Banking====================")
	print("				Banking near you		")
	print("		Press					")
	print("		1. Check balance			")
	print("		2. Withdraw				")
	print("		3. Deposit					")
	print("		4. Exit					")
						
	menu_number = input("Enter a number: ")
				
	match menu_number:
		case "1":
			print("You have a balance of #1000")
				
				
		case "2":
			withdraw_amount = int(input("How much do you want to withdraw: "))
						
			if balance >= withdraw_amount:
				balance = balance - withdraw_amount
				print("Withdrawal Successful....You have ", balance)
						
					
			else:
				print("Insufficient Balance....Try Again")
					
					
		case "3":
			deposit_amount = int(input("How much do you want to deposit: "))
						
			balance = balance + deposit_amount
			print("Deposit successful, New balance is", balance)
					
				
		case "4":
			print("Thank you for banking with us!")
			break	
		case _:
			print("Invalid input....Try Again")
			
