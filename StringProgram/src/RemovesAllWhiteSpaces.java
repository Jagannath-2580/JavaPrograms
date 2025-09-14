public class RemovesAllWhiteSpaces {
    public static void main(String[] args) {
        String str = "J A G  A NNA TH";
        String str1 = str.replaceAll("\\s", "");  // Removes all whitespaces
        
        System.out.println(str1);  // Output: "JAGANNATH"
    }
}
