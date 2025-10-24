import java.util.Scanner;
class WholeSquareCube1{
	public static void main(String argv[]){
		Scanner sc = new Scanner(System.in);
		int a, b, c, d;
		System.out.println("Enter a :");
		a = sc.nextInt();
		System.out.println("Enter b :");
		b = sc.nextInt();
		c = a * a + b * b + 2 * a * b;
		d = a * a * a + b * b * b + 3 * a * a * b;
		System.out.println(" c =" + c);
		System.out.println(" d =" + d);
	}
}