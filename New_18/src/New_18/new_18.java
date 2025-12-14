package New_18;

import java.util.Scanner;

public class new_18 {

	public static void main(String[] args) {
		
		Scanner scanner = new Scanner(System.in);
		
		int a,b;
		
		System.out.print("Please write the a: ");
		a = scanner.nextInt();
		System.out.print("\nPlease write the b: ");
		b = scanner.nextInt();
		
		int result_of_the_method = carp(a,b);

		System.out.println("\nConclusion is " + result_of_the_method + ".");
	}
	public static int carp(int x, int y) {
		
		int conclusion = x*y;
		
		return conclusion;
		
	}

}
