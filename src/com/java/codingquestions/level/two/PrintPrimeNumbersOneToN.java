package com.java.codingquestions.level.two;

import java.util.Scanner;

public class PrintPrimeNumbersOneToN {
    static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter Number : ");
        int number = scanner.nextInt();

        for (int num = 2; num <= number; num++) {
            boolean isPrime = true;
            for (int i = 2; i <= num / 2; i++) {
                if (num % i == 0) {
                    isPrime = false;
                    break;
                }
                if (isPrime) {
                    System.out.println(num);
                }
            }
        }
        scanner.close();


    }
}