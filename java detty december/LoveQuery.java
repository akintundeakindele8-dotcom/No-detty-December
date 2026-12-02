 import java.util.Scanner;
public class LoveQuery{
	public static boolean numberOfPetal(int number1, int number2){
		if(number1 % 2 == 0 && number2 % 2 != 0 || number2 % 2 == 0 && number1 % 2 != 0){
			return true;
		}
		return false;
	}
	public static void printSummary(boolean result){
		System.out.printf("It is %b that they are in love", result);
	}
	public static void main(){
		Scanner input = new Scanner(System.in);
		System.out.print("Enter your number of petals: ");
			int number1 = input.nextInt();
		System.out.print("Enter her number of petals: ");
			int number2 = input.nextInt();
		 printSummary(numberOfPetal(number1, number2));
	}

}