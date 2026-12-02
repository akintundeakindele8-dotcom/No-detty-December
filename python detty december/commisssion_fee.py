def collecton_rate(number_of_delivery):
	return (number_of_delivery / 100.0) * 100.0
		
	
def wage(number_of_delivery):
	if collecton_rate(number_of_delivery) >= 70:
		return collecton_rate(number_of_delivery) * 500 + 5000
	
	elif collecton_rate(number_of_delivery) >= 60:
		return collecton_rate(number_of_delivery) * 250 + 5000
	
	elif collecton_rate(number_of_delivery) >= 50:
		return collecton_rate(number_of_delivery) * 200 + 5000
	
	else:
		return collecton_rate(number_of_delivery) * 160 + 5000
	
	

def print_summary(number_of_delivery, wage):
	print("For", number_of_delivery, "successful deliveries, the driver got", wage, " as pay.");
	

print_summary(80, wage(80))
print_summary(25, wage(25))		
		
	
