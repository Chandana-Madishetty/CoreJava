class AreaRectangleSquare{
	public static void main(String argv[]){
		double length, breadth, side, areaOfRectangle, perimeterOfRectangle, areaOfSquare, perimeterOfSquare;
		length = 22.34;
		breadth = 34.09;
		side = 54.0191;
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