import java.util.Scanner;
public class CreditCardValidation{
	public static long toCollectNumber(long value){
		
		if(number.length() >= 13 && number.length() <=16){
			number = Long.parseLong(value);	
		}
		else{
			System.out.print("Invalid entry");
		}	

		return number;		
	}
	public static long toValidateInput(long number){
		String num = Long.toString(number);
		long sum = 0;
		long sumForSingleDigits = 0;
		long total = sum + sumForSingleDigits;
		for(; number > 0;){
			long secondToLastDigit = (number / 10) % 10;
			
			long secondToLastDigitMultiple = secondToLastDigit * 2;
				if(secondToLastDigitMultiple > 9){
						long firstdigit = secondToLastDigitMultiple / 10;
						long seconddigit = secondToLastDigitMultiple % 10;
						sum = firstdigit + seconddigit;
				}
				else{
					sumForSingleDigits += secondToLastDigitMultiple;
				}
				
			number = number - secondToLastDigit;
		}
			                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       			return number + 1;
			
	}
	public static void main(){
		Scanner input = new Scanner(System.in);
		System.out.print("Enter a number: ");
		String value = input.nextLine();
		long number = toCollectNumber(value);
		System.out.print(toValidateInput(number));
	}


	
}