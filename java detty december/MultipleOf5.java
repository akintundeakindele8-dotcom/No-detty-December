public class MultipleOf5{
	public static int sumOfMultipleOf5(int number){
		int sum = 0;
		for(int numbers = number; numbers <= 100; numbers ++){
			if(numbers % 5 == 0){
				sum += numbers;
				System.out.println(numbers);
			}
		}

		return sum;
	}
	public static void printSummary(int number){
		System.out.printf("The sum is %d", number);
	}
	public static void main(String[] args){
		printSummary(sumOfMultipleOf5(16));

	}
}