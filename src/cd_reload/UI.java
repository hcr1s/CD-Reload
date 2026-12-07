package cd_reload;
import java.util.Scanner;
import java.util.ArrayList;

public class UI {
    private static final Scanner scanner = new Scanner(System.in);
    
    public void title(String text) {
        System.out.println("\n---- " + text + " ----" );
    }

    public void pause() {
        askString("Press Enter to continue");
    } 

    public void clear() {
        // ANSI escape code: clear screen and move cursor to the top left
        System.out.print("\033[H\033[2J"); 
        System.out.flush();
    }

    public void error (String text) {
        System.out.println("Error: " + text);
    }

    public void info (String text) {
        System.out.println(text);
    }
    
    public int mainMenu() {
        clear();
        title("Main Menu");
        
        System.out.println("1. Data Capture");
        System.out.println("2. Search");
        System.out.println("3. Minimum Price");
        System.out.println("4. Maximum Price");
        System.out.println("5. Average Price");
        System.out.println("6. List");
        System.out.println("7. Exit");

        return readChoice(7);
    }

    public int discActionsMenu() {
        title("Disc Operations");
        
        System.out.println("1. Update");
        System.out.println("2. Delete");
        System.out.println("3. Back");

        return readChoice(3);
    }

    public int updateDiscMenu() {
        title("Disc Update");
        
        System.out.println("1. Name");
        System.out.println("2. Price");
        System.out.println("3. Category");
        System.out.println("4. Year");
        System.out.println("5. Used");
        System.out.println("6. ID");
        System.out.println("7. Back");

        return readChoice(7);
    }

    public int filterDiscMenu() {
        title("Filter Disks");

        System.out.println("1. Name");
        System.out.println("2. Price Range");
        System.out.println("3. Category");
        System.out.println("4. Year");
        System.out.println("5. Used");
        System.out.println("6. All Disks");
        System.out.println("7. Back");

        return readChoice(7);
    }

    public void showDiskList(ArrayList<DiskDB> list) {
        title("Disk List");

        if (list.isEmpty()) {
            error("No matching disks found.");
        } else {
            for (DiskDB d : list) {
                System.out.println("ID: " + d.getId() + " | Name: " + d.getName()
                        + " | Price: " + d.getPrice() + " euro | Category: " + d.getCategory()
                        + " | Year: " + d.getYear() + " | Used: " + (d.getUsedState() ? "yes" : "no"));
            }
            info("Total: " + list.size());
        }
    }

    public void showDisk(DiskDB d) {
        title("Disk " + d.getId());
        
        System.out.println("Name: " + d.getName());
        System.out.println("Category: " + d.getCategory());
        System.out.println("Price: " + d.getPrice());
        System.out.println("Year: " + d.getYear());
        System.out.println("Used: " + (d.getUsedState() ? "yes" : "no"));
    }


    private int readChoice(int max) {
        System.out.print("Choose a menu option: ");

        try {
            int choice = Integer.parseInt(
                scanner.nextLine().trim()
            );

            if (choice >= 1 && choice <= max) {
                return choice;
            }
            error("Choose a number between 1 and " + max + ".");
        } catch (NumberFormatException e) {
            System.out.println("Invalid input!");
        }

        return 0;
    }
    
    public String askString(String prompt) {
        System.out.print(prompt + ": ");
        return scanner.nextLine().trim();
    }

    public int askInt(String prompt) {
        while (true) {
            try {
                return Integer.parseInt(askString(prompt));
            } catch (NumberFormatException e) {
                System.out.println("Enter a whole number.");
            }
        }
    }

    public boolean askYesNo(String prompt) {
        while (true) {
            String s = askString(prompt + " (y/n)").toLowerCase();
            if (s.equals("y")) return true;
            if (s.equals("n")) return false;
            System.out.println("Enter y or n.");
        }
    }
}
