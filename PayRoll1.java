import java.util.Scanner;
class PayRoll1{
	public static void main(String argv[]){
		Scanner sc = new Scanner(System.in);
		double houseRentAllowances, droughtAllowances, providentFund,incomeTax,netSalary, basicSalary;
		System.out.println("Enter Basic Salary:");
		basicSalary = sc.nextDouble();
		System.out.println("Enter House Rent Allowances:");
		houseRentAllowances = sc.nextDouble();
		System.out.println("Enter Drought Allowances:");
		droughtAllowances = sc.nextDouble();
		System.out.println("Enter Provident Fund:");
		providentFund = sc.nextDouble();
		System.out.println("Enter Income Tax:");
		incomeTax = sc.nextDouble();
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