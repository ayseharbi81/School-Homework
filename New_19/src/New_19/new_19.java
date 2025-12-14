package New_19;

import java.util.Scanner;

public class new_19 {

	public static void main(String[] args) {
		
		// girilen 5 tane sayinin tek micift mi oldugunu bulduran programi yaziniz. Tek mi cift mi oldugunu
		// metotta buldursun. Sayilar mainde alinsin. Metotlara kadar olan tum konulari kullanmaya calisin.
		
		Scanner scanner = new Scanner(System.in);
		
		System.out.println("Please 5 numbers to check them even or odd; ");

		int[] numbers = new int[5];
		int i = 0;
		
		while (i<5)
		{
			numbers[i] = scanner.nextInt();
			i++;
		}
		
		even_or_odd (numbers);
	}
	
	public static void even_or_odd(int[] numbers) {
		
		for (int i = 0; i < numbers.length; i++)
		{
			if (numbers[i] % 2 == 0)
			{
				System.out.println(numbers[i] + " is even.");
			}
			else 
			{
				System.out.println(numbers[i] + " is odd.");
			}
		}
		
	}

}
