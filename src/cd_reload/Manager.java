package cd_reload;

import java.util.NoSuchElementException;
import java.util.ArrayList;

public class Manager {
    private final UI ui = new UI();

    public void run() {
        IO.loadDisks("data.csv");

        try {
            boolean running = true;
            while (running) {
                switch (ui.mainMenu()) {
                    case 1 -> capture();
                    case 2 -> search();
                    case 3 -> showExtreme(true);
                    case 4 -> showExtreme(false);
                    case 5 -> average();
                    case 6 -> list();
                    case 7 -> running = false;
                    case 0 -> {}
                    default -> ui.error("Not implemented yet.");
                }
            }
        } catch (NoSuchElementException e) {
            ui.info("Input closed. Exiting.");
        }
    }

    private void capture() {
        ui.title("Data Capture");

        int id = ui.askInt("ID");
        while (DiskDB.getDiskById(id) != null) {
            ui.error("ID already exists.");
            id = ui.askInt("ID");
        }
        
        String name = ui.askString("Name");
        int price = ui.askInt("Price");
        String category = ui.askString("Category");
        int year = ui.askInt("Year");
        boolean used = ui.askYesNo("Used");

        DiskDB.createDisk(id, price, year, name, category, used);
        
        ui.pause();
    }

    private void search() {
        ui.title("Search");
        int id = ui.askInt("ID");

        DiskDB d = DiskDB.getDiskById(id);
        if (d == null) {
            ui.error("No disk with ID " + id + ".");
            ui.pause();
            return;   
        }

        boolean back = false;
        while (!back) {
            ui.clear();
            ui.showDisk(d);

            switch (ui.discActionsMenu()) {
                case 1 -> d = update(d);
                case 2 -> {
                    if (ui.askYesNo("Delete this disk")) {
                        DiskDB.deleteDisk(d.getId());
                        ui.info("Deleted.");
                        ui.pause();
                        back = true;
                    }
                }
                case 3 -> back = true;
                default -> {}
            }
        }
    }

    private DiskDB update(DiskDB d) {
        int id = d.getId();
        int price = d.getPrice();
        int year = d.getYear();
        String name = d.getName();
        String category = d.getCategory();
        boolean used = d.getUsedState();

        switch (ui.updateDiscMenu()) {
            case 1 -> name = ui.askString("New name");
            case 2 -> price = ui.askInt("New price");
            case 3 -> category = ui.askString("New category");
            case 4 -> year = ui.askInt("New year");
            case 5 -> used = ui.askYesNo("Used");
            case 6 -> {
                int newId = ui.askInt("New ID");

                if (newId == id) {
                    return d;
                }

                if (DiskDB.getDiskById(newId) != null) {
                    ui.error("ID already exists.");
                    ui.pause();
                    return d;
                }

                DiskDB.deleteDisk(id);
                DiskDB.createDisk(newId, price, year, name, category, used);
                return DiskDB.getDiskById(newId);
            }
            default -> {
                return d;
            }
        }

        DiskDB.updateDisk(id, price, year, name, category, used);
        return d;
    }

    private void list() {
        ui.clear();
        ArrayList<DiskDB> list;

        int choice = ui.filterDiscMenu();
        while (choice == 0) {
            choice = ui.filterDiscMenu();
        }

        switch (choice) {
            case 1 -> list = DiskDB.getDisksByName(ui.askString("Name"));
            case 2 -> {
                int min = ui.askInt("Minimum price");
                int max = ui.askInt("Maximum price");

                while (max < min) {
                    ui.error("Maximum price cannot be lower than minimum price.");
                    max = ui.askInt("Maximum price");
                }

                list = DiskDB.getDisksByPriceRange(min, max);
            }
            case 3 -> list = DiskDB.getDisksByCategory(ui.askString("Category"));
            case 4 -> list = DiskDB.getDisksByYear(ui.askInt("Year"));
            case 5 -> list = DiskDB.getDisksByUsedState(ui.askYesNo("Used"));
            case 6 -> list = DiskDB.getAllDisks();
            default -> {
                return;
            }
        }

        ui.title("Disk List");

        if (list.isEmpty()) {
            ui.error("No matching disks found.");
        } else {
            for (DiskDB d : list) {
                ui.showDisk(d);
            }
            ui.info("Total: " + list.size());
        }
        ui.pause();
    }

    private void showExtreme(boolean min) {
        ui.title(min ? "Cheapest" : "Most Expensive");

        for (DiskDB d : DiskDB.getDisksByExtremePrice(min)) {
            ui.showDisk(d);
        }

        ui.pause();
    }

    private void average() {
        ui.title("Average Price");

        if (DiskDB.getAllDisks().isEmpty()) {
            ui.error("No Disks are available");
        } else {
            ui.info(String.format("%.2f", DiskDB.getAverageDiskPrice()) + " euro");
        }

        ui.pause();
    }
}