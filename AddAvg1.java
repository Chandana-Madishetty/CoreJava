import java.util.Scanner;//scanner
class AddAvg1{
	public static void main(String argv[]){
		Scanner sc = new Scanner(System.in);//obeject sc
		//create variables 
		int a, b, add;
		double avg;
		//read the values to variables 
		System.out.println("Enter value for a:");
		a = sc.nextInt();
		System.out.println("Enter value for b:");
		b = sc.nextInt();
		//calculations
		add = a + b;
		avg = add/2.0;
		//print results
		System.out.println(" add=" + add + " avg=" + avg);
		
	}

}