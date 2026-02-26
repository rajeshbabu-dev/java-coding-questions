package com.java.codingquestions.level.two;

import java.util.Scanner;

public class CheckNumberIsPrime {
    static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter Number");
        int number = scanner.nextInt();

        if (number < 2)
            System.out.println("Not a Prime Number");
        else {
            for (int i = 2; i <= number / 2; i++) {
                if (number % i == 0) {
                    System.out.println("Not a Prime Number");
                    return;
                }
            }
        }
        System.out.println("Prime Number");
    }
}
