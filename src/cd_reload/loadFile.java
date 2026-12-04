package cd_reload;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class loadFile {
    private static Disks disks = new Disks();
    private static ui ui = new ui();
    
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

                disks.createDisk(id, (int) price, year, name, category, is_used);
            }
        } catch (FileNotFoundException e) {
            ui.error("File not found: " + fileName);
        }
    }
}