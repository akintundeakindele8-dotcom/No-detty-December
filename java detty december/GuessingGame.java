import java.util.Scanner;
public class GuessingGame{
	public static void main(String[] args){
		Scanner input = new Scanner(System.in);
		int correctAnswer = 67;
		System.out.print("Guess a number: ");
			int guessedNumber = input.nextInt();
		while(guessedNumber != correctAnswer){
			
			if(guessedNumber < 60){
				System.out.println("You are too low");
			}
			else if(guessedNumber > 67){
				System.out.println("You are too high");
			}
			else if(guessedNumber >= 60 && guessedNumber < 67 ){
				System.out.println("You are almost there");

			}			
			System.out.print("Guess a number: ");
				guessedNumber = input.nextInt();
			
		}
		if(guessedNumber == correctAnswer ){
				System.out.println("We have a winner!!!");
		}
	}	
	
}