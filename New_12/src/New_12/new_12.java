package New_12;

import java.util.Scanner;

public class new_12 {

	public static void main(String[] args) {
		
		Scanner scanner = new Scanner(System.in);
		
		int a = 1;
		
		while (a == 1)
		{
			System.out.print("Please write a number that you want to check is it primal or not: ");
			int number = scanner.nextInt();
			
			boolean is_it_primal = false;
			
			for (int i = 2; i < number; i++)
			{
				if (number % i == 0)
				{
					is_it_primal = false;
					break;
				}
				else 
				{
					is_it_primal = true;
				}
			}
			
			if (is_it_primal)
			{
				System.out.println(number + " is a primal number.");
			}
			else 
			{
				System.out.println(number + " is not a primal number.");
			}
			
			System.out.print("\nDo you want to continue? (Yes: 1 / No: 0): ");
			a = scanner.nextInt();
		}
	}

}
