package com.hk;

import java.util.Scanner;

public class PalindromeString {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String input = sc.nextLine();  // take input as string

        // Reverse the string using StringBuilder
        String reverse = new StringBuilder(input).reverse().toString();

        // Compare original and reversed string
        if (input.equals(reverse)) {
            System.out.println(input + " is a Palindrome");
        } else {
            System.out.println(input + " is not a Palindrome");
        }
    }
}
