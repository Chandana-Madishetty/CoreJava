class WholeSquareCube{
	public static void main(String argv[]){
		int a, b, c, d;
		a = 3;
		b = 5;
		c = a * a + b * b + 2 * a * b;
		d = a * a * a + b * b * b + 3 * a * a * b;
		System.out.println(" c =" + c);
		System.out.println(" d =" + d);
	}
}