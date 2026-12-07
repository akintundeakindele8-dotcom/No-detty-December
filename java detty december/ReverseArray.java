public class ReverseArray{
	public static void main(String[] args){
		int[] number = {1, 2, 3, 4, 5};
		int[] reversedNumber = new int[reversedNumber.length];
		for(int index = 0; index < number.length; index++ ){
			reversedNumber[index] = number[number.lenght - 1 - index];
		}
		for(int index = 0 index < reversedNumber.length; index++){
			System.out.print(reversedNumber[index]);
		}
	}
	
}