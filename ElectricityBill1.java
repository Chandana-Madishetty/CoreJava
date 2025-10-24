import java.util.Scanner;
class ElectricityBill1{
	public static void main(String argv[]){
		Scanner sc = new Scanner(System.in);
		int previousReading, presentReading, totalUnitsConsumed;
		double perUnitCost, billAmount;
		System.out.println("Enter previousReading :");
		previousReading =sc.nextInt();
		System.out.println("Enter presentReading :");
		presentReading =sc.nextInt();
		System.out.println("Enter perUnitCost :");
		perUnitCost =sc.nextDouble();
		totalUnitsConsumed = previousReading - presentReading;
		billAmount = totalUnitsConsumed * perUnitCost;
		System.out.println("previous month reading=" + previousReading + " units");
		System.out.println("present month reading=" + presentReading + " units");
		System.out.println("Total Units Consumed=" + totalUnitsConsumed + " units");
		System.out.println("perUnitCost=" + perUnitCost +" Rs/-");
		System.out.println("billAmount=" + billAmount + " Rs/-");

	}

}