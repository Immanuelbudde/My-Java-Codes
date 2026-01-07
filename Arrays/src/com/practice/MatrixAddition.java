package com.practice;
import java.util.Scanner;

public class MatrixAddition {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int arr1[][] = new int[3][3];
        int arr2[][] = new int[3][3];
        int res[][] = new int[3][3];

        //System.out.println("Enter the elements for first matrix:");
        for (int i = 0; i < arr1.length; i++) {
            for (int j = 0; j < arr1[i].length; j++) {
                System.out.println("Element [" + i + "]:[" + j + "] ");
                arr1[i][j] = sc.nextInt();
            }
        }

        //System.out.println("\nEnter the elements for second matrix:");
        for (int i = 0; i < arr2.length; i++) {
            for (int j = 0; j < arr2[i].length; j++) {
                System.out.println("Element [" + i + "]:[" + j + "] ");
                arr2[i][j] = sc.nextInt();
            }
        }

        // Performing addition
        for (int i = 0; i < arr1.length; i++) {
            for (int j = 0; j < arr1[i].length; j++) {
                res[i][j] = arr1[i][j] + arr2[i][j];
            }
        }

        //System.out.println("\nResultant Matrix after Addition:");
        for (int i = 0; i < res.length; i++) {
            for (int j = 0; j < res[i].length; j++) {
                System.out.print(res[i][j] + " ");
            }
            System.out.println();
        }

        sc.close();
    }
}
