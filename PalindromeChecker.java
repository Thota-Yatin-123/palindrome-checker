import java.util.Scanner;

public class PalindromeChecker {

	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		System.out.println("Enter a number:");
		int n = scan.nextInt();
		
		int i = n;
		int digit;
		int reverse = 0;
		while (i > 0) {
			digit = i % 10;
			reverse = reverse * 10 + digit;
			i /= 10;
		}
		
		if (reverse == n) {
			System.out.println(n + " is a palindrome number");
		}
		else {
			System.out.println(n + " is not a palindrome number");
		}
		scan.close();
		

	}

}
