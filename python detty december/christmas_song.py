def to_print_last_line(number):
	if number < 2:
		print("A partridge in a pear tree\n")
	
	else:
		print("And a partridge in a pear tree\n")
	

def to_print_first_line():
	print("My true love gave to me")

def print_verse_line2():
	print("Two Turtle doves")

def print_verse_line_3():
	print("Three French hens")

def print_verse_line_4():
	print("Four calling birds")

def print_verse_line_5():
	print("Five golden rings")

def print_verse_line_6():
	print("Six geese a-laying")

def print_verse_line_7():
	print("Seven swans a-swimming")

def print_verse_line_8():
	print("Eight maids a-milking")

def print_verse_line_9():
	print("Nine ladies dancing")

def print_verse_line_10():
	print("Ten lords a-leaping")

def print_verse_line_11():
	print("Eleven pipers piping")

def print_verse_line_12():
	print("Twelve drummers drumming")

def print_day(number):
	print("On the", number, "day of Christmas")
		
 


counter = 0
while counter < 12:
	counter += 1
	match(counter):
		case 1:
			print_day(counter)
			to_print_first_line()
			to_print_last_line(counter)
					

		case 2:
			print_day(counter)
			to_print_first_line()
			print_verse_line2()
			to_print_last_line(counter)
					

		case 3:
			print_day(counter)
			to_print_first_line()
			print_verse_line_3()
			print_verse_line2()
			to_print_last_line(counter)
					


		case 4:
			print_day(counter)
			to_print_first_line()
			print_verse_line_4()
			print_verse_line_3()
			print_verse_line2()
			to_print_last_line(counter)

					


		case 5:
			print_day(counter)
			to_print_first_line()
			print_verse_line_5()
			print_verse_line_4()
			print_verse_line_3()
			print_verse_line2()
			to_print_last_line(counter)

					


		case 6:
			print_day(counter)
			to_print_first_line()
			print_verse_line_6()
			print_verse_line_5()
			print_verse_line_4()
			print_verse_line_3()
			print_verse_line2()
			to_print_last_line(counter)

					


		case 7:
			print_day(counter)
			to_print_first_line()
			print_verse_line_7()
			print_verse_line_6()
			print_verse_line_5()
			print_verse_line_4()
			print_verse_line_3()
			print_verse_line2()
			to_print_last_line(counter)

					


		case 8:
			print_day(counter)
			to_print_first_line()
			print_verse_line_8()
			print_verse_line_7()
			print_verse_line_6()
			print_verse_line_5()
			print_verse_line_4()
			print_verse_line_3()
			print_verse_line2()
			to_print_last_line(counter)

					


		case 9:
			print_day(counter)
			to_print_first_line()
			print_verse_line_9()
			print_verse_line_8()
			print_verse_line_7()
			print_verse_line_6()
			print_verse_line_5()
			print_verse_line_4()
			print_verse_line_3()
			print_verse_line2()
			to_print_last_line(counter)

							



		case 10:
			print_day(counter)
			to_print_first_line()
			print_verse_line_10()
			print_verse_line_9()
			print_verse_line_8()
			print_verse_line_7()
			print_verse_line_6()
			print_verse_line_5()
			print_verse_line_4()
			print_verse_line_3()
			print_verse_line2()
			to_print_last_line(counter)

							



		case 11:
			print_day(counter)
			to_print_first_line()
			print_verse_line_11()
			print_verse_line_10()
			print_verse_line_9()
			print_verse_line_8()
			print_verse_line_7()
			print_verse_line_6()
			print_verse_line_5()
			print_verse_line_4()
			print_verse_line_3()
			print_verse_line2()
			to_print_last_line(counter)

							




		case 12:
			print_day(counter)
			to_print_first_line()
			print_verse_line_12()
			print_verse_line_11()
			print_verse_line_10()
			print_verse_line_9()
			print_verse_line_8()
			print_verse_line_7()
			print_verse_line_6()
			print_verse_line_5()
			print_verse_line_4()
			print_verse_line_3()
			print_verse_line2()
			to_print_last_line(counter)
							
			
		