import java.util.Scanner;
public class PrimeNumberChecker{
	public static void main(String[] args){
		Scanner input = new Scanner(System.in);
		System.out.print("Enter a number: ");
			int number = input.nextInt();
		int counter = 0;
		
		for(int count = 1; count <= number; count++){
			if(number % count == 0){
				counter++;
				
			}
	
		}
		if(counter == 2){
			System.out.println("It is a prime number");		
		}
				
		else{
			System.out.println("It is not a prime number");	
		}	
		for(int count2 = 1; count2 <= number; count2++){
			counter = 0;
			for(int count3 = 1; count3 <= count2; count3++){
				if(count2 % count3 == 0){
					counter++;
				}

			}
			if(counter == 2){
				System.out.println(count2);		
			}

		}
		
	
	
	
	}
	
	
	
}
