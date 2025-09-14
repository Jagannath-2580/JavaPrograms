package com.nit.hk.test;

public class _01Test {
    public static void main(String[] args) {
        int row = 6;
        for (int i = 0; i < row; i++) {
            for (int j = 0; j <= i; j++) {
                System.out.print("*");
            }
            System.out.println();  // Move to the next line after printing each row of stars
        }
    }
}
