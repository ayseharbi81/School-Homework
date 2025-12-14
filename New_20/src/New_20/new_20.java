package New_20;

import java.util.Scanner;

public class new_20 {

	public static void main(String[] args) {
		
		// Kullanici hesabina ancak 3 kez yanlis girebilir. 3' unu de yanlis girerse hesap kilitlenir. 
		// Dogru girdiginde atmden kendi hesabi hakkinda yapabileceği islemleri switch-case ile yaziniz.
		// Hesap parolasi metottan girilecek. Bu metot hesap parolasinin dogrulugunu boolean veri tipinde 
		// geri dondurecek.
		// switch-case yapisi da metotta olacak. 
		// kosul, scanner, switch-case, dongu, metot yapilari kullanilacak.
		
		Scanner scanner = new Scanner(System.in);
		
		int password = 2750, trying, i = 1;
		
		System.out.print("Please write your password: ");
		
		while (i <= 3)
		{
			trying = scanner.nextInt();
			
			if (try_password(trying, password))
			{
				bank();
			}
			else 
			{
				i++;
				if (i == 4)
				{
					break;
				}
				System.out.println("The password is wrong. Please try again: ");
			}
		}
		
		if (i == 4)
		{
			System.out.println("Your accaount has been blocked cause of so many trying.");
		}
	}
	
	public static boolean try_password(int trying, int password) {
		
		boolean tried = false;
		
		if (trying == password)
		{
			tried = true;
		}
		else 
		{
			tried = false;
		}
		
		return tried;
	}
	
	public static void bank() {
		
		Scanner scanner = new Scanner(System.in);
		
		int balance = 1000, money,a, b;
		
		System.out.println("--------------WELCOME--------------");
		System.out.println("\n  1) Balance Check" +
				           "\n  2) Load Money" +
				           "\n  3) Draw Money");
		System.out.print("\n\n    Please choose the process you want: ");
		
		int process = scanner .nextInt();
		
		switch (process) 
		{
			case 1:
				System.out.println("Your current balance is: " + balance + " TL.");
				System.out.println("Wanna do something more? (Yes: 1 / No: 0)");
				a = scanner.nextInt();
				if (a == 1)
				{
					bank();
				}
			break;
			case 2: 
				System.out.println("Please write the money you wanna load: ");
				money = scanner.nextInt();
				System.out.println("Do you want to see your current balance? (Yes: 1 / No: 0)");
				a = scanner.nextInt();
				balance += money;
				if (a == 1)
				{
					System.out.println("Your current balance is " + balance + " TL.");
				}
				System.out.println("Wanna do something more? (Yes: 1 / No: 0)");
				b = scanner.nextInt();
				if (b == 1)
				{
					bank();
				}
			break;
			case 3: 
				System.out.println("Please write the money you wanna draw: ");
				money = scanner.nextInt();
				System.out.println("Do you want to see your current balance? (Yes: 1 / No: 0)");
				a = scanner.nextInt();
				balance -= money;
				if (a == 1)
				{
					System.out.println("Your current balance is " + balance + " TL.");
				}
				System.out.println("Wanna do something more? (Yes: 1 / No: 0)");
				b = scanner.nextInt();
				if (b == 1)
				{
					bank();
				}
			break;

			default:
				System.out.println("You wrote a wrong number. You can take your card back.");
			break;
				
		}
		
	}

}
