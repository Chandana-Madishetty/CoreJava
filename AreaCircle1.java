import java.util.Scanner;
class AreaCircle1{
	public static void main(String argv[]){
		Scanner sc = new Scanner(System.in);
		double radius, areaOfCircle, perimeter;
		System.out.println("Enter radius :");
		radius = sc.nextDouble();
		areaOfCircle = 3.14 * radius * radius;
		perimeter = 2 * 3.14 * radius;
		System.out.println(" Area of circle =" + areaOfCircle);
        System.out.println(" Perimeter =" + perimeter);		
	}
}