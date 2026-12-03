public class SecondLargestArrayElement{
	public static int findSecondLargest(int[]number){
		int[] number = new int[1];
		for(int index = 0; index < number.length; index++){
			if(number[0] > number[1] ){
				return number[1];
			}
				return number[0];
		
		}
	}
	public static int findSecondLargest(int[]numbers, int[]numbers2){
		int[] numbers = new int[1];
		int[] numbers2 = new int[1];
		int largestNumber = 0;
		for(int index = 0; index < numbers.length; index++){
			if(numbers[0] > numbers[1] ){
				return numbers[1];
			}
				return numbers [0];
		
		}
		for(int index = 0; index < numbers2.length; index++){
			if(numbers2[0] > numbers2[1] ){
				return numbers2[1];
			}
				return numbers2[0];
		
		}


			

	
	}
	public static void main(String[] args){
		findSecondLargest({2, 5});
		findSecondLargest({2, 4}, {5, 6});
		System.out.print(findSecondLargest({2, 5}));
		System.out.print(findSecondLargest({2, 4}, {5, 6}));
);
	}

}