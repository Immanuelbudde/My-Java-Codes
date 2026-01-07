package com.practice;

import java.util.Scanner;

public class MegaPrimeNumber {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int number = scanner.nextInt();

        if (isPrime(number) && allDigitsPrime(number)) {
            System.out.println(number + " is a Mega Prime Number.");
        } else {
            System.out.println(number + " is NOT a Mega Prime Number.");
        }

        scanner.close();
    }
    public static boolean isPrime(int num) {
        if (num < 2) {
            return false;
        }

        for (int i = 2; i <= Math.sqrt(num); i++) {
            if (num % i == 0) {
                return false;
            }
        }

        return true;
    }
    public static boolean allDigitsPrime(int num) {
        while (num > 0) {
            int digit = num % 10;
            if (digit != 2 && digit != 3 && digit != 5 && digit != 7) {
                return false;
            }
            num /= 10;
        }
        return true;
    }
}