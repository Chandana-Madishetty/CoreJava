import java.util.Scanner;
class SimpleInterest1{
	public static void main(String argv[]){
		Scanner sc = new Scanner(System.in);
		 double principleAmount, time, rateOfInterest,simpleInterest;		 
		 System.out.println("Enter principleAmount :");
		 principleAmount = sc.nextDouble();
		 System.out.println("Enter time :");
		 time = sc.nextDouble();
		 System.out.println("Enter rateOfInterest :");
		 rateOfInterest= sc.nextDouble();
		 simpleInterest = (principleAmount * time * rateOfInterest)/100;
		 System.out.println("Simple Interest calculation");
		 System.out.println("--------------------------------");
		 System.out.println(" Principle Amount =" + principleAmount + "RS/-");
		 System.out.println(" Time =" + time + "years");
		 System.out.println("Rate of Interest =" + rateOfInterest + "%");
		 System.out.println("--------------------------------");
		 System.out.println("SimpleInterest =" + simpleInterest );
	}
}