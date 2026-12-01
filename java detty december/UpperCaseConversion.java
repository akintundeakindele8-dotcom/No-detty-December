public class UpperCaseConversion{
	public static String toUpperCase(String name){
		String word = "";
		for(int index = 0; index < name.length(); index++){
			char letter = name.charAt(index);
			if(letter >= 97 && letter <= 122){
				letter  = (char)(letter - 32);	
				word += letter;
			}
			else{
				word += letter;
			}
		}
			return word;	
	}
	public static void printOutput(String name, String nameInUpperCase){
		System.out.printf("%s in uppercase is %s%n", name, nameInUpperCase);
	}
	public static void main(String[] args){
		printOutput("the lord is good", toUpperCase("The lord is good"));
	}


}