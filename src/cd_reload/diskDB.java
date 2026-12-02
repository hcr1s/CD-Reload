package cd_reload;

import java.util.*;

public class diskDB {
    public disk createDisk(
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
        
        return newDisk;
    }
    
    public disk getDiskById(ArrayList<disk> list, int id) {
        for (disk disk : list) {
            if (disk.getId() == id) {
                return disk;
            } else {
                System.out.println("Couldn't find a 'Disk' with this 'ID'.");
                return null;
            }
        }
        
        return null;
    }
    
    public disk updateDisk(ArrayList<disk> list, int id) {
        return new disk();
    }
}
