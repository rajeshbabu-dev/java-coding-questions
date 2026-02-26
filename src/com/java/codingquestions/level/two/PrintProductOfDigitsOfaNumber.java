package com.java.codingquestions.level.two;

import java.util.Scanner;

public class PrintProductOfDigitsOfaNumber {
    static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter Number :");
        int number = scanner.nextInt();
        int product = 1;
        int digit = 0;
        while (number > 0){
            digit = number % 10;
            number /= 10;
            product *= digit;
        }
        System.out.println("Product Of Digits = " + product);
    }
}
