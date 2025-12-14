package New_6;

import java.util.Scanner;

public class new_6 {

	public static void main(String[] args) {

		Scanner scanner = new Scanner(System.in);
		
        System.out.println("Please write your name: ");
        String name = scanner.nextLine();
        
        System.out.println("Please yoru surname too: ");
        String surname = scanner.nextLine();
        
        System.out.println("Please write the lesson name: ");
        String lesson = scanner.nextLine();
        
        System.out.println("Please write your first exam result: ");
        double exam1 = scanner.nextDouble();
        
        System.out.println("Please write your second exam result: ");
        double exam2 = scanner.nextDouble();
        
        System.out.println("Please write your final exam result: ");
        double finale = scanner.nextDouble();
        
        System.out.println("Your name and surname is: " + name + " " + surname);
        System.out.println("Lesson name: " + lesson + ";\n");
        System.out.println("First exam: " + exam1 + "\nSecond exam: " + exam2 + "\nFinal exam: " + finale);
        
        double arithmetic = (exam1*0.3) + (exam2*0.3) + (finale*0.4);
        System.out.println("And your arithmetic is: " + arithmetic);
        
        if (arithmetic < 50)
        {
        	System.out.println("You couldn't pass the lesson.");
        }
        else if (arithmetic >= 50 && arithmetic < 60)
        {
        	System.out.println("You passed with D.");
        }
        else if (arithmetic >= 60 && arithmetic < 70)
        { 
        	System.out.println("You passed with C.");
        }
        else if (arithmetic >= 70 && arithmetic < 80)
        {
        	System.out.println("You passed with B.");
        }
        else if (arithmetic >= 80 && arithmetic < 90)
        {
        	System.out.println("You passed with BA.");
        }
        else if (arithmetic >= 90 && arithmetic <100)
        {
        	System.out.println("You passed with A.");
        }
        else if (arithmetic==100)
        {
        	System.out.println("You passed with A+.");
        }
	}

}
