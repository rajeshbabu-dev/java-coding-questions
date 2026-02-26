package com.java.codingquestions.level.two;

import java.util.Scanner;

public class CheckNumberIsPalindrome {
    static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter Number : ");
        int number = scanner.nextInt();
        int reverse = 0;
        int temp = number;
        int digit = 0;
        while (number>0){
            digit = number % 10;
            reverse = reverse * 10 + digit;
            number = number / 10;
        }
        if (temp == reverse) {
            System.out.println("The Number Is Palindrome ");
        }else
            System.out.println("The Number Is Not Palindrome");

    }
}
