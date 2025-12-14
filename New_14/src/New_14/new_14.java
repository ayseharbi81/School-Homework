package New_14;

import java.util.Scanner;

public class new_14 {

	public static void main(String[] args) {
		
		Scanner scanner = new Scanner(System.in);
		
		System.out.print("Please give the length of the array: ");
		int length = scanner.nextInt();
		scanner.nextLine();
		
		String[] names = new String[length];
		
		for (int i = 0; i < length ; i++)
		{
			System.out.println("Please write the " + (i+1) + ". name: ");
			names[i] = scanner.nextLine();
		}
		
		System.out.println("The array is: ");
		for (int i = 0; i < length ; i++)
		{
			System.out.print(names[i] + " , ");
		}
	}

}
