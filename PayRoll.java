class PayRoll{
	public static void main(String argv[]){
		double houseRentAllowances, droughtAllowances, providentFund,incomeTax,netSalary, basicSalary;
		basicSalary = 50000.00;
		houseRentAllowances = 0.40;
		droughtAllowances = 0.30;
		providentFund = 0.10;
		incomeTax = 0.05;
		netSalary = basicSalary + houseRentAllowances + droughtAllowances - providentFund - incomeTax;
		System.out.println(" Employee PayRoll ");
		System.out.println("----------------------------");
		System.out.println(" Basic Slaray =" + basicSalary + "RS/-");
		System.out.println(" House Rent Allowances=" + houseRentAllowances + " RS/-");
		System.out.println(" Drought Allowances=" + droughtAllowances + " RS/-");
		System.out.println(" Provident Fund=" + providentFund + " RS/-");
		System.out.println(" Income Tax =" + incomeTax  + " RS/-");
		System.out.println("----------------------------");
		System.out.println(" Net Salary=" + netSalary);
	}

}