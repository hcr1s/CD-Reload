package cd_reload;


public class manager {
    private final ui ui = new ui();
    private final diskDB db = new diskDB();

    public void run() {
        try {
            // disks.addAll(io.load("data.csv"));
        } catch (Exception e) {
            ui.error("Could not load data: " + e.getMessage());
            ui.pause();
        }


        boolean running = true;
        while (running) {
            switch (ui.mainMenu()) {
                case 1 -> capture();
                case 2 -> search();
                case 6 -> running = false;
                case 0 -> {}
                default -> ui.error("Not implemented yet.");
            }
        }
    }

    private void capture() {
        ui.title("Data Capture");

        int id = ui.askInt("ID");
        String name = ui.askString("Name");
        int price = ui.askInt("Price");
        String category = ui.askString("Category");
        int year = ui.askInt("Year");
        boolean used = ui.askYesNo("Used");

        disks.add(db.createDisk(id, price, year, name, category, used));
    }

    private void search() {
        ui.title("Search");
        int id = ui.askInt("ID");

        disk d = db.getDiskById(disks, id);
        if (d == null) {
            ui.error("No disk with ID " + id + ".");
        } else {
            ui.info("Name: " + d.getName());
        }
    }


}