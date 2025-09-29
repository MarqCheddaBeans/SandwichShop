package com.pluralsight;

import java.sql.SQLOutput;
import java.util.Scanner;

public class SandwichApp {

    public static void main(String[] args) {
        //Create scanner to receive user input
        Scanner myScanner = new Scanner(System.in);

        //Store sandwich prices in doubles named small and large
        double small = 5.45;
        double large = 8.95;

        //Print out text welcoming customer and asking for size of sandwich
        System.out.println("Welcome to MarqsSandwichShop!");
        System.out.println("What size would you like for your sandwich? \n Small: $5.45 \n Large: $8.95");

        //Store user input of sandwich size in String named size
        String size = myScanner.nextLine();

        //Ask user for age
        System.out.println("Please enter your age for possible discount: ");

        //Store user input for their age in an int named age
        int age = myScanner.nextInt();

        //Calculate student discount for small sandwiches
        if (size.equalsIgnoreCase("Small") && age <= 17) {

            System.out.println("You receive a student discount of 10%! \nYour balance is $" + small * .9);
        }

        //Calculate senior discount for small sandwiches
        if (size.equalsIgnoreCase("Small") && age >= 65){

            System.out.println("You receive a senior discount of 20%! \n Your balance is $" + small * .8);
        }

        //Calculate student discount for large sandwiches
        if (size.equalsIgnoreCase("Large") && age <= 17) {

            System.out.println("You receive a student discount of 10%! \nYour balance is $" + large * .9);
        }

        //Calculate senior discount for large sandwiches
        if (size.equalsIgnoreCase("Large") && age >= 65){

            System.out.println("You receive a senior discount of 20%! \n Your balance is $" + large * .8);
        }

        //if user does not meet requirements for senior or student discount, give normal price for small sandwich
        if (size.equalsIgnoreCase("Small") && age < 65 && age > 17){

            System.out.println("No Discount! \nYour balance is $" + small);
        }

        //if user does not meet requirements for senior or student discount, give normal price for large sandwich
        if (size.equalsIgnoreCase("Large") && age < 65 && age > 17){

            System.out.println("No Discount! \nYour balance is $" + large);
        }

    }


}
