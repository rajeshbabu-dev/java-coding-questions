package com.java.codingquestions.level.two;

import java.util.Scanner;

public class SmallestDigitInNumber {
    static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter Number :");
        int number = scanner.nextInt();
        int digit = 0, smallestDigit = 9;

        while (number > 0) {
            digit = number % 10;
            if (digit < smallestDigit) {
                smallestDigit = digit;
            }
            number = number/10;
        }
        System.out.println("Smallest Digit : " + smallestDigit);
        scanner.close();
    }
}
