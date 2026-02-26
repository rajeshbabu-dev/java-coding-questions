package com.java.codingquestions.level.two;

import java.util.Scanner;

public class CheckNumberIsArmstrong {
    static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
//        Checking The Number Is Armstrong Or Not
        System.out.println("Enter Number : ");
        int number = scanner.nextInt();
        int count = 0;
        int newnum =  number;
        int armstrong = 0, digit;
        int originalNumber = number;
        while (number > 0){
            number = number/10;
            count++;
        }
        while (newnum > 0){
            digit = newnum % 10;
            int power = 1;
            for (int i = 1; i <= count; i++){
                power = power * digit;
            }
            armstrong = armstrong+power;
            newnum /= 10;
        }

        if (originalNumber == armstrong) {
            System.out.println("The Number Is Armstrong");
        }else
            System.out.println("The Number Is Not Armstrong");
    }
}
