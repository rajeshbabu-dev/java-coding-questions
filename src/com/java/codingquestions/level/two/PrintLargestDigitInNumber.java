package com.java.codingquestions.level.two;

import java.util.Scanner;

public class PrintLargestDigitInNumber {
    static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter Number :");
        int number = scanner.nextInt();
        int digit = 0, largestDigit = 0;

        while (number > 0) {
            digit = number % 10;
            if (digit > largestDigit) {
                largestDigit = digit;
            }
            number = number/10;
        }
        System.out.println("Largest Digit : " + largestDigit);
    }
}
