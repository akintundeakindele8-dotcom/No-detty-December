public class FibonacciSeries{
	public static void main(String[] args){
		int previousnumber = 0;
		int beforePreviousNumber = 1;
		while(beforePreviousNumber < 100){
			System.out.println(beforePreviousNumber);
			int fibonacciNumber = previousnumber + beforePreviousNumber;
			previousnumber = beforePreviousNumber;
			beforePreviousNumber = fibonacciNumber;
		}
	}
}