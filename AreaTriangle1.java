import java.util.Scanner;
class AreaTriangle1{
	public static void main(String argv[]){
		Scanner sc = new Scanner(System.in);
		//create variable
		double base, height, area;
		//read the values to variables
		System.out.println("Enter base:");
		base = sc.nextDouble();
		System.out.println("Enter height:");
		height = sc.nextDouble();
		//calculations
 		area = 0.5*base*height;
		//print
		System.out.println("area=" + area);
	}
}