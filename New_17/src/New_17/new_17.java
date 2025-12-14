package New_17;

public class new_17 {

	public static void main(String[] args) {
		
		print();
		
		int number1 = 10, number2 = 5;
		add(number1, number2);
	}
	
	//methods
	public static void print() {
		
		System.out.println("Hello World!");
		
	}
	public static void add(int number1, int number2) {
		
		int total = number1 + number2;
		int minus = number1 - number2;
		System.out.println("Total is: " + total + ".\nMinus is: " + minus + ".");
		
	}

}
