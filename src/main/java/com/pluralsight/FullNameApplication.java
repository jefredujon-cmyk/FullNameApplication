package com.pluralsight;

import java.util.Scanner;

public class FullNameApplication {

    static Scanner nameScanner = new Scanner(System.in);

    public static void main(String[]args){

    System.out.println(" Enter your name");
    System.out.println("First name: ");
    String firstName = nameScanner.nextLine();

    System.out.println("Middle name: ");
        String middleName = nameScanner.nextLine();

    System.out.println( "Last Name: ");
    String lastName = nameScanner.nextLine();

    System.out.println( firstName + "," + middleName + "," + lastName);





    }
}

















