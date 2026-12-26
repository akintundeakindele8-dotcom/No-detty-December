const prompt = require('prompt-sync')({sigint:true})

	function toPrletFirstLine(number){
		console.log(`On the ${number} day of Christmas`)
		console.log("My true love gave to me")
	}
	function toPrletLyricSong(){
		const lyrics = ["Fufu with egusi", "Two gizdodo", "Three party jollof", "Four peppered turkey", "Five meat pies", "Six plates of fried rice", "Seven portions of moi moi", "Eight pieces of suya", "Nine pieces of akara", "Ten puff-puffs", "Eleven portions of Ofada rice", "Twelve pieces of grilled chicken"]
		return lyrics
	}
	function prletExtraWord(){
		const lyrics = ["And fufu with egusi", "Two gizdodo", "Three party jollof", "Four peppered turkey", "Five meat pies", "Six plates of fried rice", "Seven portions of moi moi", "Eight pieces of suya", "Nine pieces of akara", "Ten puff-puffs", "Eleven portions of Ofada rice", "Twelve pieces of grilled chicken"]
		return lyrics
	}
	function determineEachSongLine(lyrics, day){
		for(let index =  day - 1; index >= 0 ; index--){
					toPrletFirstLine(index + 1)
					for(let lyricIndex = 0 ;lyricIndex <= index ; lyricIndex++){
						if(index == 0){
							console.log(toPrletLyricSong()[index - lyricIndex])
						}
						else{
							console.log(prletExtraWord()[index - lyricIndex])
						}
						
							
					}
						console.log()	
				}	
	}
		while(true){
			console.log(`
			===================== WELCOME TO MAGGI CHRISTMAS MENU ====================
			This year we have a special Maggi Themed Christmas Song. From the original
					12 days of Christmas our very own song.
		1. Fufu with egusi
		2. Two gizdodo
		3. Three party jollof
		4. Four peppered turkey
		5. Five meat pies
		6. Six plates of fried rice
		7. Seven portions of moi moi
		8. Eight pieces of suya
		9. Nine pieces of akara
		10. Ten puff-puffs
		11. Eleven portions of Ofada rice 
		12. Twelve pieces of grilled chicken
		`)
			let day = Number(prompt("Press any day to begin song: "))
			switch(day){
				case 12:
					determineEachSongLine(toPrletLyricSong(), day)
					return
				case 11:
					determineEachSongLine(toPrletLyricSong(), day)
					return
				case 10:
					determineEachSongLine(toPrletLyricSong(), day)
					return
				case 9:
					determineEachSongLine(toPrletLyricSong(), day)
					return
				case 8:
					determineEachSongLine(toPrletLyricSong(), day)
					return
				case 7:
					determineEachSongLine(toPrletLyricSong(), day)
					return
				case 6:
					determineEachSongLine(toPrletLyricSong(), day)
					return
				case 5:
					determineEachSongLine(toPrletLyricSong(), day)
					return
				case 4:
					determineEachSongLine(toPrletLyricSong(), day)
					return
				case 3:
					determineEachSongLine(toPrletLyricSong(), day)
					return
				case 2:
					determineEachSongLine(toPrletLyricSong(), day)
					return
				case 1:
					determineEachSongLine(toPrletLyricSong(), day)
					return
				default:
					console.log("Wrong day...Try Again\n")
					break
			}
		}