package com.java.codingquestions.level.two;

import java.util.Scanner;

public class PrintSumOfDigitsOfaNumber {
    static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter Number :");
        int number = scanner.nextInt();
        int sum = 0;
        int digit = 0;
        while (number>0){
            digit = number % 10;
            number = number/10;
            sum = sum + digit;
        }
        System.out.println("Sum Of Digits = " + sum);
    }
}
