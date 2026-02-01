package homework;

import java.util.ArrayList;
import java.util.Scanner;

public class ListStringEx {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<String> movies = new ArrayList<>();
        movies.add("Inception");
        movies.add("Avatar");
        movies.add("Interstellar");
        movies.add("The Matrix");
        movies.add("Avengers");

        System.out.println("Available movies:");
        for (int i = 0; i < movies.size(); i++) {
            System.out.println((i + 1) + " - " + movies.get(i));
        }

        System.out.println("Choose a movie to watch (number):");
        int choice = sc.nextInt();

        if (choice >= 1 && choice <= movies.size()) {
            System.out.println("You are watching: " + movies.get(choice - 1) + " ");
        } else {
            System.out.println("Invalid choice!");
        }
    }
}