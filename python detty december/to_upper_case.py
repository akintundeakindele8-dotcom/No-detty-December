def to_upper_case(name):
	word = ""
	for letter in name:
		letter = ord(letter)
		if letter in range(97, 123):
			letter = letter - 32
			word += chr(letter)
		else:
			word += chr(letter)
	return word


print(to_upper_case("the lord is good"))	
