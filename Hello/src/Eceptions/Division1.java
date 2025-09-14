package Eceptions;

public class Division1 {
	public static void main(String[] args) {
		try {
		    int a=Integer.parseInt(args[0]);
		    int b=Integer.parseInt(args[1]);
		    int c=a/b;
		
		    System.out.println(c);
		}
		catch(ArrayIndexOutOfBoundsException e){
			System.out.println("pleaes pass atleast two integer value");
			
		}
		catch(NumberFormatException e){
			System.out.println("please pass pass only integer value");
			
		}
		catch (ArithmeticException e) {
			System.out.println("please do not pass second value as zero");
		}
		

	}


}
