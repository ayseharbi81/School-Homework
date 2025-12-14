package New_16;

import java.util.Scanner;

public class new_16 {

	public static void main(String[] args) {
		
		Scanner scanner = new Scanner(System.in);
		
		System.out.println("Welcome to prime checker!\n  Please write the 5 numbers that you want to check if it is prime or not:\n");
		
		int[] array = new int[5];
		
		for (int j = 0; j < array.length; j++)
		{
			array[j] = scanner.nextInt();
			scanner.nextLine();
		}
		boolean primal = false;
		int counter = 0;
		
		for (int i : array) 
		{
			for (int j = 2; j < i; j++)
			{
				if (i % j == 0)
				{
					primal = false;
					break;
				}
				else 
				{
					primal = true;
				}
			}
			
			if (primal)
			{
				System.out.println(i + " is a primal number.");
				counter++;
			}
			
		} 
		
		System.out.println("There are " + counter + " times primal in the array.");
		

	}

}
