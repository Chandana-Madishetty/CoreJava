import java.util.Scanner;
class SquareCube1{
	public static void main(String argv[]){
		Scanner sc= new Scanner(System.in);
		//create variable
		int a, square, cube;
		//read the values to variables
		System.out.println("Enter value for a:");
		a = sc.nextInt();
		//calculations
		square = a * a;
		cube = a * a * a;
		//print result
		System.out.println(" square= " + square + " cube= " + cube);
	}
}