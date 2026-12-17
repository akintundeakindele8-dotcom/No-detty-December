def toPrintFirstLine(number):
	print("On the", number, "day of Christmas")
	print("My true love gave to me")
	
def toPrintLyricSong():
	lyrics = ["A partridge in a pear tree", "Two turtle doves", "Three French hens", "Four calling birds", "Five golden rings", "Six geese a-laying", "Seven swans a-swimming", "Eight maids a-milking", "Nine ladies dancing", "Ten lords a-leaping", "Eleven pipers piping", "Twelve drummers drumming"]
	return lyrics
	
		
for index in range (len(toPrintLyricSong())):
	toPrintFirstLine(index + 1)
	for lyricIndex in range (index + 1):
		print(toPrintLyricSong()[index - lyricIndex])
	print(" ")
		
	
