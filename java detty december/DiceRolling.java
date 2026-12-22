import java.util.Random;
public class DiceRolling{
	private static final Random randomNumbers = new Random();
	public static int toRollDie(){
		return randomNumbers.nextInt(1, 7);

        }
	public static int[] getDieCombination(int totalRolls){
		int[] frequency = new int[13];
		for(int roll = 0; roll < totalRolls; roll++){
            		frequency[toRollDie() + toRollDie()]++;
        	}
		return frequency;
    	}
	public static void main(String[] args){
        	int firstDie = toRollDie();
        	int secondDie = toRollDie();
        	int sum = firstDie + secondDie;
		int[] frequency = getDieCombination(36_000_000);
        	System.out.printf("%s%10s%n", "Sum", "Frequency");
        	for(int index = 2; index < frequency.length; index++){
            		System.out.printf("%d%, 10d%n", index, frequency[index]);

        	}
    	}
   
}