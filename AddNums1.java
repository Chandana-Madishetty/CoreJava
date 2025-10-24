import java.util.Scanner;
class AddNums1{
	public static void main(String argv[]){
		Scanner sc = new Scanner(System.in);
		int a,b,c;
		System.out.println("Enter a :");
		a = sc.nextInt();
		System.out.println("Enter b :");
		b = sc.nextInt();
		c = a + b;
		System.out.println(" a=" + a + " b=" + b + " c=" + c);
	}
}