package New_15;

import java.util.Scanner;

public class new_15 {

	public static void main(String[] args) {
		
			Scanner scanner = new Scanner(System.in);
			
			System.out.println("Please write the length of the array: ");
			int length = scanner.nextInt();
			scanner.nextLine();
			
			
			String[] Names = new String[length];
			
			System.out.println("Please write the names:");
			for (int i = 0; i < length; i++)
			{
				Names[i] = scanner.nextLine();
			}
			
			System.out.println("The array is:\n");
			
			// Using foreach :
			for (String x : Names) 
			{
				System.out.println(x);
			}
			
			
	}

}
