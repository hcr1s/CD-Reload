package cd_reload;

import java.util.*;

public class DiskDB {
    private int id, price, year;
    private String name, category;
    private boolean is_used;

    private static ArrayList<DiskDB> disks = new ArrayList<>();
    private static UI ui = new UI();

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
        DiskDB newDisk = new DiskDB();

        newDisk.id = id;
        newDisk.price = price;
        newDisk.year = year;
        newDisk.name = name;
        newDisk.category = category;
        newDisk.is_used = is_used;

        disks.add(newDisk);
    }

    public static DiskDB getDiskById(int id) {
        for (DiskDB d : disks) {
            if (d.getId() == id) {
                return d;
            }
        }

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
        DiskDB diskToUpdate = getDiskById(id);

        if (diskToUpdate != null) {
            diskToUpdate.price = price;
            diskToUpdate.year = year;
            diskToUpdate.name = name;
            diskToUpdate.category = category;
            diskToUpdate.is_used = is_used;
        }
    }

    public static void deleteDisk(int id) {
        DiskDB diskToDelete = getDiskById(id);

        if (diskToDelete != null) {
            disks.remove(diskToDelete);
        }
    }

    public static ArrayList<DiskDB> getAllDisks() {
        return new ArrayList<>(disks);
    }
    
    public static ArrayList<DiskDB> getDisksByName(String name) {
        ArrayList<DiskDB> list = new ArrayList<>();

        for (DiskDB d : disks) {
            if (d.name.toLowerCase().contains(name.toLowerCase())) {
                list.add(d);
            }
        }

        return list;
    }

    public static ArrayList<DiskDB> getDisksByPriceRange(int min, int max) {
        ArrayList<DiskDB> list = new ArrayList<>();

        for (DiskDB d : disks) {
            if (d.price >= min && d.price <= max) {
                list.add(d);
            }
        }

        return list;
    }

    public static ArrayList<DiskDB> getDisksByCategory(String category) {
        ArrayList<DiskDB> list = new ArrayList<>();

        for (DiskDB d : disks) {
            if (d.category.equalsIgnoreCase(category)) {
                list.add(d);
            }
        }

        return list;
    }

    public static ArrayList<DiskDB> getDisksByYear(int year) {
        ArrayList<DiskDB> list = new ArrayList<>();

        for (DiskDB d : disks) {
            if (d.year == year) {
                list.add(d);
            }
        }

        return list;
    }

    public static ArrayList<DiskDB> getDisksByUsedState(boolean used) {
        ArrayList<DiskDB> list = new ArrayList<>();

        for (DiskDB d : disks) {
            if (d.is_used == used) {
                list.add(d);
            }
        }

        return list;
    }

    public static ArrayList<DiskDB> getDisksByExtremePrice(boolean min) { // Parameter: true for minimum price, false for maximum price.
        ArrayList<DiskDB> list = new ArrayList<>();

        if (!disks.isEmpty()) {
            int price = disks.get(0).price;

            for (DiskDB d : disks) {
                if (min && d.price < price || !min && d.price > price) {
                    price = d.price;
                }
            }

            for (DiskDB d : disks) {
                if (d.price == price) {
                    list.add(d);
                }
            }
        } else {
            ui.error("No Disks are available");
        }

        return list;
    }
    
    public static double getAverageDiskPrice() {
        if (disks.isEmpty()) {
            return 0.0;
        }

        long sum = 0;
        
        for (DiskDB d : disks) {
            sum += d.price;
        }
        
        return (double) sum / disks.size();
    }
}