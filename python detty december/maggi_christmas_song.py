def to_print_first_line(number):
	print("On the", number, "day of Christmas")
	print("My true love gave to me")
	
def to_print_lyric_song():
	lyrics = ["Fufu with egusi", "Two gizdodo", "Three party jollof", "Four peppered turkey", "Five meat pies", "Six plates of fried rice", "Seven portions of moi moi", "Eight pieces of suya", "Nine pieces of akara", "Ten puff-puffs", "Eleven portions of Ofada rice", "Twelve pieces of grilled chicken"]
	return lyrics
	
def print_extra_word():
	lyrics = ["And fufu with egusi", "Two gizdodo", "Three party jollof", "Four peppered turkey", "Five meat pies", "Six plates of fried rice", "Seven portions of moi moi", "Eight pieces of suya", "Nine pieces of akara", "Ten puff-puffs", "Eleven portions of Ofada rice", "Twelve pieces of grilled chicken"]
	return lyrics
	
def determine_each_song_line(lyrics, day):
	for index in range(day-1, -1, -1):
		to_print_first_line(index + 1)
		for lyric_index in range(0, index+1):
			if index == 0:
				print(to_print_lyric_song()[index - lyric_index ])			
			else:
				print(print_extra_word()[index - lyric_index])
		print()
					
	
while True:
	print("		===================== WELCOME TO MAGGI CHRISTMAS MENU ====================")
	print("		This year we have a special Maggi Themed Christmas Song. From the original")
	print("				  12 days of Christmas our very own song.")
	print("1. Fufu with egusi")
	print("2. Two gizdodo")
	print("3. Three party jollof")
	print("4. Four peppered turkey")
	print("5. Five meat pies")
	print("6. Six plates of fried rice")
	print("7. Seven portions of moi moi")
	print("8. Eight pieces of suya")
	print("9. Nine pieces of akara")
	print("10. Ten puff-puffs")
	print("11. Eleven portions of Ofada rice")
	print("12. Twelve pieces of grilled chicken")

	day = int(input("Press any day to begin song: "))
	print()
	match day:
		case 12:
			determine_each_song_line(to_print_lyric_song(), day)
			break
		case 11:
			determine_each_song_line(to_print_lyric_song(), day)
			break
		case 10:
			determine_each_song_line(to_print_lyric_song(), day)
			break
		case 9:
			determine_each_song_line(to_print_lyric_song(), day)
			break
		case 8:
			determine_each_song_line(to_print_lyric_song(), day)
			break
		case 7:
			determine_each_song_line(to_print_lyric_song(), day)
			break
		case 6:
			determine_each_song_line(to_print_lyric_song(), day)
			break
		case 5:
			determine_each_song_line(to_print_lyric_song(), day)
			break
		case 4:
			determine_each_song_line(to_print_lyric_song(), day)
			break
		case 3:
			determine_each_song_line(to_print_lyric_song(), day)
			break
		case 2:
			determine_each_song_line(to_print_lyric_song(), day)
			break
		case 1:
			determine_each_song_line(to_print_lyric_song(), day)
			break
		case _:
			print("Wrong day...Try Again", end="")
			
			
		