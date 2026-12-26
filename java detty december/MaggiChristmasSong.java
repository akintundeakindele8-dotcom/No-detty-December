import java.util.Scanner;
public class MaggiChristmasSong{
	public static void toPrintFirstLine(int number){
		System.out.printf("\nOn the %d day of Christmas\n", number);
		System.out.print("My true love gave to me\n");
	}
	public static String[] toPrintLyricSong(){
		String[] lyrics = {"Fufu with egusi", "Two gizdodo", "Three party jollof", "Four peppered turkey", "Five meat pies", "Six plates of fried rice", "Seven portions of moi moi", "Eight pieces of suya", "Nine pieces of akara", "Ten puff-puffs", "Eleven portions of Ofada rice", "Twelve pieces of grilled chicken"};
		return lyrics;
	}
	public static String[] printExtraWord(){
		String[] lyrics = {"And fufu with egusi", "Two gizdodo", "Three party jollof", "Four peppered turkey", "Five meat pies", "Six plates of fried rice", "Seven portions of moi moi", "Eight pieces of suya", "Nine pieces of akara", "Ten puff-puffs", "Eleven portions of Ofada rice", "Twelve pieces of grilled chicken"};

		return lyrics;
	}
	public static void determineEachSongLine(String[] lyrics, int day){
		for(int index =  day - 1; index >= 0 ; index--){
					toPrintFirstLine(index + 1);
					for(int lyricIndex = 0; lyricIndex <= index ; lyricIndex++){
						if(index == 0){
							System.out.print(toPrintLyricSong()[index - lyricIndex]);
						}
						else{
							System.out.print(printExtraWord()[index - lyricIndex]);
						}
						
							System.out.println();
					}
						System.out.println();	
				}	
	}
	public static void main(String[] args){
		Scanner input = new Scanner(System.in);
		while(true){
			String mainMenu = """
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
		""";
			System.out.print(mainMenu);
			System.out.print("Press any day to begin song: ");
				int day = input.nextInt();
			switch(day){
				case 12:
					determineEachSongLine(toPrintLyricSong(), day);
					return;
				case 11:
					determineEachSongLine(toPrintLyricSong(), day);
					return;
				case 10:
					determineEachSongLine(toPrintLyricSong(), day);
					return;
				case 9:
					determineEachSongLine(toPrintLyricSong(), day);
					return;
				case 8:
					determineEachSongLine(toPrintLyricSong(), day);
					return;
				case 7:
					determineEachSongLine(toPrintLyricSong(), day);
					return;
				case 6:
					determineEachSongLine(toPrintLyricSong(), day);
					return;
				case 5:
					determineEachSongLine(toPrintLyricSong(), day);
					return;
				case 4:
					determineEachSongLine(toPrintLyricSong(), day);
					return;
				case 3:
					determineEachSongLine(toPrintLyricSong(), day);
					return;
				case 2:
					determineEachSongLine(toPrintLyricSong(), day);
					return;
				case 1:
					determineEachSongLine(toPrintLyricSong(), day);
					return;
				default:
					System.out.print("Wrong day...Try Again\n");
					System.out.print(mainMenu);
					break;
			}
		}
	}
}