package cd_reload;
import java.util.Scanner;

public class ui {
    private final Scanner scanner = new Scanner(System.in);

    public int mainMenu() {
        System.out.println("\n--- Main Menu ---");
        System.out.println("1. dataCapture");
        System.out.println("2. Search");
        System.out.println("3. Min");
        System.out.println("4. Max");
        System.out.println("5. Average");
        System.out.println("6. Exit");

        return readChoice(6);
    }

    public int discActionsMenu() {
        System.out.println("\n--- Disc operations ---");
        System.out.println("1. Update");
        System.out.println("2. Delete");
        System.out.println("3. Back");

        return readChoice(3);
    }

    public int updateDiscMenu() {
        System.out.println("\n--- Disc Update ---");
        System.out.println("1. Name");
        System.out.println("2. Price");
        System.out.println("3. Category");
        System.out.println("4. Year");
        System.out.println("5. Is_used");
        System.out.println("6. ID");
        System.out.println("7. Back");

        return readChoice(7);
    }


    private int readChoice(int max) {
        System.out.print("Choose a menu option: ");

        if (!scanner.hasNextLine()) {
            return 0;
        }

        try {
            int choice = Integer.parseInt(
                scanner.nextLine().trim()
            );

            if (choice >= 1 && choice <= max) {
                return choice;
            }
        } catch (NumberFormatException e) {
            System.out.println("Invalid input!");
        }

        return 0;
    }
}
