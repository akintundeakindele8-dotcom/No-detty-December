import java.util.Scanner;
public class AtmSimulator{
	public static void main(String[] args){
		Scanner input = new Scanner(System.in);
		double balance = 1000;
		while(true){
			String atmMachine = """
			====================Welcome to NBS Banking====================
						Banking near you
			Press
			1. Check balance
			2. Withdraw
			3. Deposit
			4. Exit
			""";
			System.out.print(atmMachine);
			System.out.print("Enter a number: ");
				int atmMachineSelection = input.nextInt();
			switch(atmMachineSelection){
				case 1-> {
					System.out.println("You have a balance of #1000");

				}
				case 2->{
					System.out.print("How much do you want to withdraw: ");
						double withdrawAmount =  input.nextDouble();
					if(balance >= withdrawAmount){
						balance = balance - withdrawAmount;
						System.out.printf("Withdrawal Successful....You have %.2f remaining%n", balance);
						
					}
					else{
						System.out.println("Insufficient Balance...Try again");
						

					}
				}
				case 3->{
					System.out.print("How much do you want to deposit: ");
						double depositAmount =  input.nextDouble();
						balance = balance + depositAmount;
					System.out.printf("Deposit successful, New balance is %.2f%n", balance);
					
				}
				case 4->{
					System.out.println("Thank you for banking with us!");
					return;
				}
				default->{
				System.out.println("Invalid input....Try Again");
				
				}
			}
		}
			
	}
}