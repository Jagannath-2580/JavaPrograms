package com.hk;
import java.util.Scanner;

public class PalindromeSimple {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num = sc.nextInt();

        int original = num;   // keep the original number
        int reverse = 0;

        while (num != 0) {
            reverse = reverse * 10 + num % 10; // build reverse number
            num = num / 10;                     // remove last digit
        }

        if (original == reverse) {
            System.out.println(original + " is a Palindrome");
        } else {
            System.out.println(original + " is not a Palindrome");
        }
    }
}
