package com.java.codingquestions.level.two;

import java.util.Scanner;

public class PrintReverseOfaNumber {
    static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter Number : ");
        int number = scanner.nextInt();
        int reverse = 0;
        int digit = 0;
        while (number>0){
            digit = number % 10;
            reverse = reverse * 10 + digit;
            number = number / 10;
        }
        System.out.println(reverse);
    }
}
