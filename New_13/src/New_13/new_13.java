package New_13;

public class new_13 {

	public static void main(String[] args) {
		int[] numbers = {1,2,3,4,5,6,7,8,9};
		
		System.out.println("The array is:\n");
		
		int total = 0;
		
		for (int i = 0; i < numbers.length; i++)
		{
			System.out.print(numbers[i] + "   ");
			total+= numbers[i];
		}
		
		System.out.println("\n\n   The total is: " + total);
	}

}
