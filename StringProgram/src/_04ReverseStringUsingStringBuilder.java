
public class _04ReverseStringUsingStringBuilder {
	public static void main(String[] args) {
		String str = "HELLO";
		
		StringBuilder sb1 =  new StringBuilder(str);
		System.out.println(sb1.reverse());
	}

}
