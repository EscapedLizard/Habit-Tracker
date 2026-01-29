import java.util.Scanner;

public class HabitTrackerApp {
    public static void main(String[] args){
        System.out.println("Welcome to the Habit Tracker App!");

        Scanner input = new Scanner(System.in);

        while (true){
            System.out.println("1) Add habit");
            System.out.println("2) Delete habit");
            System.out.println("3) Quit");
            System.out.print("Choose 1, 2, or 3: ");

            String choice = input.next();

            if (choice.equals("3")){  
                break;
            }
        }

    }
}
