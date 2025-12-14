package New_9;

import java.util.Random;

public class new_9 {

	public static void main(String[] args) {
		
		/*int i;
		for (i = 1; i<=10 ; i++)
		{
			if(i % 2 == 0) 
			{
				System.out.println("Osman");
			}
			else 
			{
				System.out.println(i);
			}
		}*/
		
		int i=1, total = 0;
		while (i<10)
		{
			if (i % 2 == 0)
			{
				System.out.println("Osman");
			}
			else 
			{
				System.out.println(i);
				total+= i;
			}
			i++;
		}
		System.out.println("Odd numbers total is " + total);
		
		
	}

}
