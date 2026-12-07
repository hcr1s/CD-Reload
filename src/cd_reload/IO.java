package cd_reload;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class IO {
    private static UI ui = new UI();
    
    public static void loadDisks(String fileName) {
        try (Scanner reader = new Scanner(new File(fileName))) {
            while (reader.hasNextLine()) {
                String[] data = reader.nextLine().split(",");

                int id = Integer.parseInt(data[0]);
                String name = data[1];
                String category = data[2];
                double price = Double.parseDouble(data[3]);
                boolean is_used = Boolean.parseBoolean(data[4]);
                int year = Integer.parseInt(data[5]);

                DiskDB.createDisk(id, (int) price, year, name, category, is_used);
            }

            if (reader.ioException() == null) {
                ui.info("File loaded successfully: " + fileName);
            } else {
                ui.error("Failed to load file: " + fileName);
            }
        } catch (FileNotFoundException e) {
            ui.error("File not found: " + fileName);
        } catch (NumberFormatException | ArrayIndexOutOfBoundsException e) {
            ui.error("Invalid data in file: " + fileName);
        }
    }
}