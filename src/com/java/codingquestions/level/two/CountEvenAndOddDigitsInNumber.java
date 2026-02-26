package com.java.codingquestions.level.two;

import java.util.Scanner;

public class CountEvenAndOddDigitsInNumber {
    static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter Number :");
        int number = scanner.nextInt();
        int digit = 0;
        int evenCount = 0, oddCount = 0;
        while (number > 0) {
            digit = number % 10;
            if (digit % 2 == 0) {
                evenCount++;
            } else
                oddCount++;
            number /= 10;
        }
        System.out.println("Even Count = " + evenCount);
        System.out.println("Odd Count = " + oddCount);



    }
}
