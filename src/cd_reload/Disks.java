package cd_reload;

import java.util.*;

public class Disks {
    private int id, price, year;
    private String name, category;
    private boolean is_used;

    private static ArrayList<Disks> disks = new ArrayList<Disks>();
    private static ui ui = new ui();
    
    public void setId(int nID) {
        id = nID;
    }

    public int getId() {
        return id;
    }

    public void setPrice(int nPrice) {
        price = nPrice;
    }

    public int getPrice() {
        return price;
    }

    public void setYear(int nYear) {
        year = nYear;
    }

    public int getYear() {
        return year;
    }

    public void setName(String nName) {
        name = nName;
    }

    public String getName() {
        return name;
    }

    public void setCategory(String nCategory) {
        category = nCategory;
    }

    public String getCategory() {
        return category;
    }

    public void setUsedState(boolean nState) {
        is_used = nState;
    }

    public boolean getUsedState() {
        return is_used;
    }

    public static void createDisk(
            int id,
            int price,
            int year,
            String name,
            String category,
            boolean is_used
    ) {
        Disks newDisk = new Disks();

        newDisk.setId(id);
        newDisk.setPrice(price);
        newDisk.setYear(year);
        newDisk.setName(name);
        newDisk.setCategory(category);
        newDisk.setUsedState(is_used);

        disks.add(newDisk);
    }

    public static Disks getDiskById(int id) {
        for (Disks d : disks) {
            if (d.getId() == id) {
                return d;
            }
        }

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
            diskToUpdate.setPrice(price);
            diskToUpdate.setYear(year);
            diskToUpdate.setName(name);
            diskToUpdate.setCategory(category);
            diskToUpdate.setUsedState(is_used);
        }
    }

    public static void deleteDisk(int id) {
        Disks diskToDelete = getDiskById(id);

        if (diskToDelete != null) {
            disks.remove(diskToDelete);
        }
    }

    public static ArrayList<Disks> getAllDisks() {
        ArrayList<Disks> list = new ArrayList<Disks>();

        for (Disks d : disks) {
            list.add(d);
        }

        return list;
    }
}