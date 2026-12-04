package cd_reload;

import java.util.*;

public class Disks {
    private int id, price, year;
    private String name, category;
    private boolean is_used;

    private static ArrayList<Disks> disks = new ArrayList();
    private static ui ui = new ui();

    public int getId() { return id; }
    public int getPrice() { return price; }
    public int getYear() { return year; }
    public String getName() { return name; }
    public String getCategory() { return category; }
    public boolean getUsedState() { return is_used; }

    public static void createDisk(
            int id,
            int price,
            int year,
            String name,
            String category,
            boolean is_used
    ) {
        Disks newDisk = new Disks();

        newDisk.id = id;
        newDisk.price = price;
        newDisk.year = year;
        newDisk.name = name;
        newDisk.category = category;
        newDisk.is_used = is_used;

        disks.add(newDisk);
    }

    public static Disks getDiskById(int id) {
        for (Disks d : disks) {
            if (d.getId() == id) {
                return d;
            }
        }

        ui.clear();
        ui.error("Couldn't find a Disk with this ID.");
        return null;
    }

    public static void updateDisk(
            int id,
            int price,
            int year,
            String name,
            String category,
            boolean is_used
    ) {
        Disks diskToUpdate = getDiskById(id);

        if (diskToUpdate != null) {
            diskToUpdate.price = price;
            diskToUpdate.year = year;
            diskToUpdate.name = name;
            diskToUpdate.category = category;
            diskToUpdate.is_used = is_used;
        }
    }

    public static void deleteDisk(int id) {
        Disks diskToDelete = getDiskById(id);

        if (diskToDelete != null) {
            disks.remove(diskToDelete);
        }
    }

    public static ArrayList<Disks> getAllDisks() {
        ArrayList<Disks> list = new ArrayList();

        for (Disks d : disks) {
            list.add(d);
        }

        return list;
    }
    
    public static ArrayList<Disks> getDisksByExtremePrice(boolean min) { // Parameter: true for minimum price, false for maximum price.
        ArrayList<Disks> list = new ArrayList();

        if (disks.size() != 0) {
            int price = disks.get(0).price;

            for (Disks d : disks) {
                if (min && d.price < price || !min && d.price > price) {
                    price = d.price;
                }
            }

            for (Disks d : disks) {
                if (d.price == price) {
                    list.add(d);
                }
            }
        } else {
            ui.error("No Disks are available");
        }

        return list;
    }
}