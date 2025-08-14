import java.util.*;
class code {
	public static void main(String[]args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Number");
		int num = sc.nextInt();

		int sum = 0;
		int product = 1;
		while(num>0) {
			int digit = num%10;
				if(digit%2==1) {
				sum+=digit;

				} else {
				product*=digit;
				}
		num/=10;
		}
		System.out.println("Sum:"+sum);
		System.out.println("Product:"+product);
	}
}
