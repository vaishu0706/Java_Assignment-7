import java.util.*;
class code {
	public static void main(String[]args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Number");
		int num = sc.nextInt();
		int sum = 0;
		while(num>0) {
			int digit = num%10;
				if(digit%2==1) {
				int suq = digit*digit;
				sum+=suq;
		}
		num/=10;
		}
		System.out.println(sum);
	}
}
