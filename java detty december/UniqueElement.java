import java.util.Arrays;
public class UniqueElement{
	public static void main(String[] args){
		int [] number = [1,2,2,3,1];
		int uniqueCounter = 0;
		int[] unique = new unique[uniqueCounter]
		for(int index = 0; index < number.length; index++){
			for(int index2 = 0; index2 < index; index++){
				if(number[index] == number[index2]){
					break;
				}
				if(index == index2){
					uniqueCounter++;
				}	
			}
		
			
		}
		for(int index = 0; index < number.length; index++){
			for(int index2 = 0; index2 < index; index++){
				if(number[index]) == unique[index2]){
					break;
				}
				if(index2 == index){
					unique[index] = number[index]
					index ++;
					
				}
						
			}
		}
		
		System.out.print(Array.toString(unique));
					
	}
	
}