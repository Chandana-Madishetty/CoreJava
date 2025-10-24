import java.util.Scanner;
class AreaRectangleSquare1{
	public static void main(String argv[]){
		Scanner sc = new Scanner(System.in);
		double length, breadth, side, areaOfRectangle, perimeterOfRectangle, areaOfSquare, perimeterOfSquare;
		System.out.println("Enter Length :");
		length = sc.nextDouble();
		System.out.println("Enter Breadth :");
		breadth = sc.nextDouble();
		System.out.println("Enter Side :");
		side = sc.nextDouble();
		areaOfRectangle = length * breadth;
		perimeterOfRectangle = 2* length * breadth;
		areaOfSquare = side * side;
		perimeterOfSquare = 4 * side;
		System.out.println("Area of Rectangle :" + areaOfRectangle + "meters");
		System.out.println("Perimeter of Rectangle :" + perimeterOfRectangle + "meters");
		System.out.println("Area of Square :" + areaOfSquare + "meters");
		System.out.println("Perimeter of Square :" + perimeterOfSquare  + "meters");
	}
}