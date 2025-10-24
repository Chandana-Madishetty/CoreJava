import java.util.Scanner;
class SalaryBonus1{
	public static void main(String argv[]){
		Scanner sc = new Scanner(System.in);
		//create 
		double salary,bonus;
		//store
		System.out.println("Enter Salary:");
		salary= sc.nextDouble();
		//calculate
		bonus=0.40*salary;
		//print
		System.out.println("bonus =" +bonus);
	}

}