import java.util.Scanner;
import java.util.ArrayList;

public class HabitTrackerApp {
    public static void main(String[] args) {
        System.out.println("Welcome to the Habit Tracker App!");

        Scanner input = new Scanner(System.in);
        ArrayList<String> habits = new ArrayList<>();


        while (true) {
            System.out.println("1) Add habit");
            System.out.println("2) Delete habit");
            System.out.println("3) Quit");
            System.out.print("Choose 1, 2, or 3: ");

            String choice = input.next();

            if (choice.equals("3")) {
                break;
            }

            switch (choice) {
                case "1":
                    System.out.print("What habit do you want to add? ");
                    String habit = input.nextLine();
                    habits.add(habit);
                    break;
                case "2":
                    System.out.print("Which habit would you like to delete? ");
                    for (int i = 0; i < habits.size(); i++) {
                        System.out.println(habits);
                    }
            }
        }
    }
    }
