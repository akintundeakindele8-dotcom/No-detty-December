def lenght_of_string(word):
	for index in range(len(word)):
		word[index] = len(word)		
	return len(word)
			


word = ["Classical", "Pop", "Rock"]

print([lenght_of_string(word)])