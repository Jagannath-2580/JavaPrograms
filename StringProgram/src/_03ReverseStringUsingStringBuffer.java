
public class _03ReverseStringUsingStringBuffer {
	public static void main(String[] args) {
		String str = "HELLO";
		
		StringBuffer sb = new StringBuffer(str);
		System.out.println(sb.reverse());
	}

}
