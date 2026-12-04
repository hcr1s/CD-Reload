package cd_reload;

import java.util.*;

public class disk {
    private int id, price, year;
    private String name, category;
    private boolean is_used;

    private static ArrayList<disk> disks = new ArrayList<disk>();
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
        disk newDisk = new disk();

        newDisk.setId(id);
        newDisk.setPrice(price);
        newDisk.setYear(year);
        newDisk.setName(name);
        newDisk.setCategory(category);
        newDisk.setUsedState(is_used);

        disks.add(newDisk);
    }

    public static disk getDiskById(int id) {
        for (disk d : disks) {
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
        disk diskToUpdate = getDiskById(id);

        if (diskToUpdate != null) {
            diskToUpdate.setPrice(price);
            diskToUpdate.setYear(year);
            diskToUpdate.setName(name);
            diskToUpdate.setCategory(category);
            diskToUpdate.setUsedState(is_used);
        }
    }

    public static void deleteDisk(int id) {
        disk diskToDelete = getDiskById(id);

        if (diskToDelete != null) {
            disks.remove(diskToDelete);
        }
    }

    public static ArrayList<disk> getAllDisks() {
        ArrayList<disk> list = new ArrayList<disk>();

        for (disk d : disks) {
            list.add(d);
        }

        return list;
    }
}