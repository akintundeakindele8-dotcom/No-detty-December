public class CommissionForWorkers{
	public static double collectonRate(double numberOfDelivery){
		return (numberOfDelivery / 100.0) * 100.0;
		
	}
	public static double wage(double numberOfDelivery){
		if(collectonRate(numberOfDelivery) >= 70){
			return collectonRate(numberOfDelivery) * 500 + 5000;
		}
		else if(collectonRate(numberOfDelivery) >= 60){
			return collectonRate(numberOfDelivery) * 250 + 5000;
		}
		else if(collectonRate(numberOfDelivery) >= 50){
			return collectonRate(numberOfDelivery) * 200 + 5000;
		}
		else{
			return collectonRate(numberOfDelivery) * 160 + 5000;
		}
	}

	public static void printSummary(double numberOfDelivery, double wage){
		System.out.printf("For %.0f successful deliveries, the driver got %.0f as pay.%n ", numberOfDelivery, wage);
	}

	public static void main(String[] args){
		printSummary(25.0, wage(collectonRate(25.0)));
		printSummary(80.0, wage(collectonRate(80.0)));
		printSummary(60.0, wage(collectonRate(60.0)));

		
		
	}
}