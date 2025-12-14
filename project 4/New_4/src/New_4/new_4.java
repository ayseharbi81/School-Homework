package New_4;

import java.util.Scanner;

public class new_4 {
	
	public static void main(String[] args) {
	
		Scanner scanner = new Scanner(System.in); 
		// nextLine string alır
		System.out.println("Please give your name: ");
		String isim = scanner.nextLine();
		System.out.println("Please give your surname: ");
		String soyisim = scanner.nextLine();
		System.out.println("Your name and surname is: " + isim + " " + soyisim);
		// nextInt int alır, nextFloat float alır, nextByte byte alır, nextDouble double alır
		System.out.println("Please give a float number: ");
		float decimal = scanner.nextFloat();
		System.out.println("The float number you wrote is: " + decimal);
	}

}
