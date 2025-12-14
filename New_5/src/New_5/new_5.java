package New_5;

public class new_5 {

	public static void main(String[] args) {
		
		String a = "5";
		String b = "10";
		System.out.println("If we calculate them in this type then it won't give us the corrct answer. As you see:");
		System.out.println(a+b);
		int x = Integer.valueOf(a);
		int y = Integer.valueOf(b);
		System.out.println("But if we change the type of them. Now we can calculate correctly. Like this:");
		System.out.println(x+y);
		// There is another way to change the types. It is "Integer.parseInt()"
		System.out.println("Now just wanted to see if it works with Integer.parseInt(). Let's see:");
		String c = "100";
		String d = "51";
		int z = Integer.parseInt(c);
		int t = Integer.parseInt(d);
		System.out.println(z-t);
		// Another trying with (exp. double a= 10.50; int b= (int)a; Let's see.
		double w= 10.50;
		int v= (int)w;
		System.out.println(v+10);
		// You can search at in a browser for type changing.
	}

}
