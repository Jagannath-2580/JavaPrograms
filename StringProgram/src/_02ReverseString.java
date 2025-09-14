public class _02ReverseString {
	public static void main(String[] args) {
		
		String str = "HELLO";
		System.out.println(str.length());
		
		//Reverse the string using charAt
		
		for(int i=str.length()-1 ; i>=0 ; i--) {
			System.out.print(str.charAt(i));
			
		}
		
		
	}

}