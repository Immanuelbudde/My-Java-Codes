package com.practice;

import java.util.Scanner;

public class NthPrimeNumber {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the value of n: ");
        int n = scanner.nextInt();

        int count = 0;
        int number = 2; 
        int nthPrime = 0;

        while (count < n) {
            if (isPrime(number)) {
                count++;
                nthPrime = number;
            }
            number++;
        }

        System.out.println("The " + n + "th prime number is: " + nthPrime);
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
}
