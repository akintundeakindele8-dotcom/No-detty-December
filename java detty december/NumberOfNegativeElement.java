public class NumberOfNegativeElement{
	public static int countingNegativeInegar(int[] number){
		int[] number = new int[number.lenght];
		int counter = 0;
		for(int index = 0; index < number.lenght; index++){
			if(number[index] < 0){
				counter++;	
			}
			return counter;
		}
		
	
	}
	public static void printSummary(int number){
		System.out.printf("There are %d number of negative elements", number);
	}
	public static void main(String[] args){
		printSummary(countingNegativeInegar({-1, 3, 4, 5,-5}));
	}
	
}