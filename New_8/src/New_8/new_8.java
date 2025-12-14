package New_8;

import java.util.Scanner;

public class new_8 {

	public static void main(String[] args) {
		
		Scanner scanner = new Scanner(System.in);
		
		System.out.println("Please write a number: ");
		int number = scanner.nextInt();
		
		int process = number % 7;
		
		switch (process)
        {
        	case 1:
        		System.out.println("Monday");
        		break;
        	case 2:
        		System.out.println("Tueasday");
        		break;
        	case 3:
        		System.out.println("Wednesday");
        		break;
        	case 4:
        		System.out.println("Thursday");
        		break;
        	case 5:
        		System.out.println("Friday");
        		break;
        	case 6:
        		System.out.println("Saturday");
        		break;
        	case 0:
        		System.out.println("Sunday");
        		break;
        	default:
        		System.out.println("You wrote something wrong!");
        		break;
        }
	        
	}

}
