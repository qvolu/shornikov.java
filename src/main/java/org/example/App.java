package org.example;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.InputMismatchException;
import java.util.Scanner;

public class App{
    public static void main( String[] args ){
        int choice = 0;
        boolean validInput = false;
        Scanner sc = new Scanner(System.in);
        System.out.println("Select a task: \n 1. Number check \n 2. Name check \n 3. Array elements multiples of 3 \n 4. Exit") ;

        while(!validInput) {
            try {
                choice = sc.nextInt();
                sc.nextLine();
                if (choice < 1 || choice > 4) {
                    System.out.println("Select a number from the list");
                    continue;
                }
                validInput = true;
            } catch (InputMismatchException e){
                System.out.println("Select a number from the list");
                sc.nextLine();
            }
        }

            switch (choice) {
                case 1:
                    boolean validNumber = false;
                    System.out.println("Enter a number:");
                    while (!validNumber) {
                        try {
                            int value = sc.nextInt();
                            if (value > 7) {
                                System.out.println("Hello");
                            }
                            validNumber = true;
                        } catch (InputMismatchException e) {
                            System.out.println("Not a number");
                            sc.nextLine();
                        }
                    }
                    break;
                case 2:
                    System.out.println("Enter a name:");
                    String line = sc.nextLine().trim();
                    if (line.equals("John")) {
                        System.out.println("Hello " + line);
                    } else {
                        System.out.println("There is no such name");
                    }
                    break;

                case 3:
                    boolean inputSize = false;
                    int sizeOfMassive = 0;

                    while (!inputSize) {
                        try {
                            System.out.println("Enter the size of the array");
                            sizeOfMassive = sc.nextInt();
                            if (sizeOfMassive <= 0) {
                                System.out.println("Array size must be greater than 0");
                                continue;
                            }
                            inputSize = true;
                        } catch (InputMismatchException e) {
                            System.out.println("Not a number");
                            sc.nextLine();
                        }
                    }

                    int[] massive = new int[sizeOfMassive];

                    for (int i = 0; i < sizeOfMassive; i++) {
                        boolean validElement = false;
                        while (!validElement) {
                            try {
                                System.out.println("Enter element " + (i + 1));
                                massive[i] = sc.nextInt();
                                validElement = true;
                            } catch (InputMismatchException e) {
                                System.out.println("Not a number, try again");
                                sc.nextLine();
                            }
                        }
                    }

                    ArrayList<Integer> result = new ArrayList<>();
                    for (int i = 0; i < massive.length; i++) {
                        if (massive[i] % 3 == 0) {
                            result.add(massive[i]);
                        }
                    }

                    System.out.println("Original array: \n" + Arrays.toString(massive) + " \n Numbers multiples of 3: \n" + result);
                    break;
                case 4:
                    break;
                default:
                    System.out.println("There is no such menu item");
            }
    }
}
