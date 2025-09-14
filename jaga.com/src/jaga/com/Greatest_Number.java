package jaga.com;

public class Greatest_Number {
    public static void main(String[] args) {
        int a = 2;
        int b = 3;
        int c = 4;

        // Determine the greatest number
        if (a >= b && a >= c) {
            System.out.println("The greatest number is: " + a);
        } 
        else if (b >= a && b >= c) {
            System.out.println("The greatest number is: " + b);
        } 
        else {
            System.out.println("The greatest number is: " + c);
        }
    }
}
