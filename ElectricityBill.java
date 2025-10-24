class ElectricityBill{
	public static void main(String argv[]){
		int previousReading, presentReading, totalUnitsConsumed;
		double perUnitCost, billAmount;
		previousReading =1000;
		presentReading =1300;
		perUnitCost =12.00;
		totalUnitsConsumed = previousReading - presentReading;
		billAmount = totalUnitsConsumed * perUnitCost;
		System.out.println("previous month reading=" + previousReading + " units");
		System.out.println("present month reading=" + presentReading + " units");
		System.out.println("Total Units Consumed=" + totalUnitsConsumed + " units");
		System.out.println("perUnitCost=" + perUnitCost +" Rs/-");
		System.out.println("billAmount=" + billAmount + " Rs/-");

	}

}