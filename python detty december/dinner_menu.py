import math
number_of_people = int(input("Enter number of people to serve: "));
print ("				Dinner Menu			")
print("			==========Dinner Menu==========		")
print("Select a pizza size")
print("press")
print("		Pizza size		Number of Slices	Price per box")
print("        	1. Sapa Size			4		     2,500")
print("        	2. Small Money			6		     2,900")
print("        	3. Big Boys			8		     4,000")
print("        	4. Odogwu			12		     5,200")

pizza_size = int(input("Enter a section number: "));
if pizza_size == 1:
	print("Sapa Size Selceted");
	needed_number_of_box = math.ceil(number_of_people / 4)
	print("The number of boxes needed is ", needed_number_of_box)
	remaining_box = (needed_number_of_box * 4) - number_of_people
	print("The remaining boxes is ", remaining_box)
	price_per_box = needed_number_of_box * 2500
	print("The price of the boxes are ", price_per_box)
		
if pizza_size == 2:
	print("Small Money Selceted");
	needed_number_of_box = math.ceil(number_of_people / 6)
	print("The number of boxes needed is ", needed_number_of_box)
	remaining_box = (needed_number_of_box * 6) - number_of_people
	print("The remaining boxes is ", remaining_box)
	price_per_box = needed_number_of_box * 2900
	print("The price of the boxes are ", price_per_box)

		
if pizza_size == 3:
	print("Big Boy Selceted");
	needed_number_of_box = math.ceil(number_of_people / 8)
	print("The number of boxes needed is ", needed_number_of_box)
	remaining_box = (needed_number_of_box * 8) - number_of_people
	print("The remaining boxes is ", remaining_box)
	price_per_box = needed_number_of_box * 4000
	print("The price of the boxes are ", price_per_box)


if pizza_size == 4:
	print("Sapa Size Selceted");
	needed_number_of_box = math.ceil(number_of_people / 12)
	print("The number of boxes needed is ", needed_number_of_box)
	remaining_box = (needed_number_of_box * 12) - number_of_people
	print("The remaining boxes is ", remaining_box)
	price_per_box = needed_number_of_box * 5200
	print("The price of the boxes are ", price_per_box)
