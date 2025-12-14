package New_11;

import java.awt.desktop.AboutHandler;
import java.util.Scanner;

public class new_11 {

	public static void main(String[] args) {
		
		System.out.println("Please write a number that you wanna check till it if there is any primal or not: ");
		Scanner scanner = new Scanner(System.in);
		int number = scanner.nextInt();
		int i,j;
		
		if (number == 1||number==0)
		{
			System.out.println(number + " is not a primal number. yuh");
		}
		else 
		{
			for (i = 2; i <= number; i++)
			{
				for (j = 2; j < i; j++)
				{
					if (i % j == 0)
						break;
				}
				if (j == i)
					System.out.println(i + " is a primal number.");
				else System.out.println(i + " is not a primal number.");
			}
		}

	}

}
