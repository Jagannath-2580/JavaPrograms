public class SwappingWithout3rdVariable {

	public static void main(String[] args) 
	{
		int a = 3; int b = 9;
		System.out.println("Before swaping a = "+a+" and b = "+b);
		a = a+b;
		b = a-b;
		a = a-b;
	
		System.out.println("After swaping a = "+a+" and b = "+b);

	}

}