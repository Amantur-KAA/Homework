package homework;

import java.util.Scanner;

public class FinalEx {

    static final String COLOR1 = "Red";
    static final String COLOR2 = "Blue";

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("Choose your favorite color: 1 Red, 2 Blue");
        int choice = sc.nextInt();

        if (choice == 1) {
            showColor(COLOR1);
        } else if (choice == 2) {
            showColor(COLOR2);
        } else {
            System.out.println("No such color!");
        }

    }

    static void showColor(final String color) {
        System.out.println("You chose the color: " + color);
    }
}