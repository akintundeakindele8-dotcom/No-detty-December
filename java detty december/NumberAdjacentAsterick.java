import java.util.Scanner;				
public class NumberAdjacentAsterick{
	public static void main(String[] args){

		Scanner input = new Scanner(System.in);
				int number = 0;

		 while(number != 22){
			System.out.print("Enter a number between 1 - 15 or enter 22 to quit inputting: ");
				number = input.nextInt();	
			if(number >= 1 && number <= 15){					
				System.out.printf("%d:", number);
				for(int star = 1; star <= number; star++){
					System.out.print("*");
				}
					
				System.out.println();
			}				
		}
	}
	
}