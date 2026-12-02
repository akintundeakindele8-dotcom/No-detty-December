import java.util.Scanner;
public class DinnerMenu{
	public static void main(String[] args){
		Scanner input = new Scanner(System.in);
		System.out.print("Enter number of people to serve: ");
			double numberOfPeople = input.nextDouble();

		
		 String DinnerMenu = """
      ==========Dinner Menu==========
	Select a pizza size
	press
		Pizza size		Number of Slices	Price per box
        	1. Sapa Size			4		     2,500
        	2. Small Money			6		     2,900
        	3. Big Boys			8		     4,000
        	4. Odogwu			12		     5,200
        """;
		System.out.print(DinnerMenu)
		System.out.print("Enter a section number: ");
			int pizzaSize = input.nextInt();
			
		if(pizzaSize == 1){
			System.out.println("Sapa Size Selceted");
				double neededNumberOfBox = Math.ceil(numberOfPeople / 4 );
			System.out.printf("The number of boxes needed is %.0f", neededNumberOfBox );
				double remainingBox = (neededNumberOfBox * 4) - numberOfPeople;
			System.out.printf("The remaining boxes is %.0f", remainingBox);
				double pricePerBox = neededNumberOfBox * 2500;
			System.out.printf("The price of the boxes are %.0f", pricePerBox);
		}
		if(pizzaSize == 2){
			System.out.println("Small Money Selceted");
				double neededNumberOfBox = Math.ceil(numberOfPeople / 6 );
			System.out.printf("The number of boxes needed is %.0f", neededNumberOfBox );
				double remainingBox = (neededNumberOfBox * 6) - numberOfPeople;
			System.out.printf("The remaining boxes is %.0f", remainingBox);
				double pricePerBox = neededNumberOfBox * 2900;
			System.out.printf("The price of the boxes are %.0f", pricePerBox);

		}
		if(pizzaSize == 3){
			System.out.println("Big Boys Selceted");
				double neededNumberOfBox = Math.ceil(numberOfPeople / 8 );
			System.out.printf("The number of boxes needed is %.0f", neededNumberOfBox );
				double remainingBox = (neededNumberOfBox * 8) - numberOfPeople;
			System.out.printf("The remaining boxes is %.0f", remainingBox);
				double pricePerBox = neededNumberOfBox * 4000;
			System.out.printf("The price of the boxes are %.0f", pricePerBox);

		}
		if(pizzaSize == 4){
			System.out.println("Odogwu Selceted");
				double neededNumberOfBox = Math.ceil(numberOfPeople / 12 );
			System.out.printf("The number of boxes needed is %.0f", neededNumberOfBox );
				double remainingBox = (neededNumberOfBox * 12) - numberOfPeople;
			System.out.printf("The remaining boxes is %.0f", remainingBox);
				double pricePerBox = neededNumberOfBox * 5200;
			System.out.printf("The price of the boxes are %.0f", pricePerBox);

		}



		


	}
	
}