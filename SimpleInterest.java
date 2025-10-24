class SimpleInterest{
	public static void main(String argv[]){
		 double principleAmount, time, rateOfInterest,simpleInterest;		 
		 principleAmount = 20000.00;
		 time = 2.5;
		 rateOfInterest = 2;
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