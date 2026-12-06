package cd_reload;

public class Manager {
    private final UI ui = new UI();
    private final DiskDB db = new DiskDB();
    private final IO io = new IO();

    public void run() {
        io.loadDisks("data.csv");

        boolean running = true;
        while (running) {
            switch (ui.mainMenu()) {
                case 1 -> capture();
                case 2 -> search();
                case 3 -> showExtreme(true);
                case 4 -> showExtreme(false);
                case 5 -> average();
                case 6 -> running = false;
                case 0 -> {}
                default -> ui.error("Not implemented yet.");
            }
        }
    }

    private void capture() {
        ui.title("Data Capture");

        int id = ui.askInt("ID");
        while (db.getDiskById(id) != null) {
           ui.error("ID already exists.");
            id = ui.askInt("ID");
        }
        
        String name = ui.askString("Name");
        int price = ui.askInt("Price");
        String category = ui.askString("Category");
        int year = ui.askInt("Year");
        boolean used = ui.askYesNo("Used");

        db.createDisk(id, price, year, name, category, used);
        
        ui.pause();
    }

    private void search() {
        ui.title("Search");
        int id = ui.askInt("ID");

        DiskDB d = db.getDiskById(id);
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
                        db.deleteDisk(d.getId());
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

    // TODO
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

                if (db.getDiskById(newId) != null) {
                    ui.error("ID already exists.");
                    ui.pause();
                    return d;
                }

                db.deleteDisk(id);
                db.createDisk(newId, price, year, name, category, used);
                return db.getDiskById(newId);
            }
            default -> {
                return d;
            }
        }

        db.updateDisk(id, price, year, name, category, used);
        return d;
    }

    private void showExtreme(boolean min) {
    ui.title(min ? "Cheapest" : "Most Expensive");

    for (DiskDB d : db.getDisksByExtremePrice(min)) {
        ui.info("ID: " + d.getId() + " Price: " + d.getPrice() + " euro - " + d.getName());
    }

    ui.pause();
}

private void average() {
    ui.title("Average Price");

    if (db.getAllDisks().isEmpty()) {
        ui.error("No Disks are available");
    } else {
        ui.info(String.format("%.2f", db.getDiskAvaragePrice()) + " euro");
    }

    ui.pause();
}
}