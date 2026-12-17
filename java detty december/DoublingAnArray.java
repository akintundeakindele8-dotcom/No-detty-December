import java.util.Arrays;
public class DoublingAnArray{
	public static int[] toDoubleAnArray(int[] numbers){
		int index = 0;
		int index2 = 0;
		int index3 = 0;
		int[] values = new int[numbers.length * 2];
		while(index != 5){
			values[index] = numbers[index3];
			index++;
			index3++;
		
			if(index3 == numbers.length-1){
				values[index] = numbers[index2]*1;
				index2++;
			}
			
			
		}			
			
		
	return values;
	}
	


	public static void main(String[] args){
		int[] numbers = {4, 5, 8};
		System.out.print(Arrays.toString(toDoubleAnArray(numbers)));	
	}

}