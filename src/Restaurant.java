import java.util.ArrayList;

public class Restaurant {
    private Kitchen kitchen;
    private Menu menu;
    private ArrayList<Staff> staffList = new ArrayList<>();
    private ArrayList<Table> tables = new ArrayList<>();
    private boolean isOpen = false;

    public Restaurant(Menu menu, Kitchen kitchen) {
        this.menu = menu;
        this.kitchen = kitchen;
    }

    public ArrayList<Staff> getStaffList() {
        return staffList;
    }

    public ArrayList<Table> getTables() {
        return tables;
    }

    public Menu getMenu() {
        return menu;
    }

    public boolean isOpen() {
        return isOpen;
    }

    public void open() {
        if (!isOpen) {
            isOpen = true;
            System.out.println("Restaurant is now open!");
        } else {
            System.out.println("Restaurant is already ooen.");
        }
    }

    public void close() {
        if (isOpen) {
            isOpen = false;
            System.out.println("Restaurant is now closed!");
        } else {
            System.out.println("Restaurant is already closed.");
        }
    }

    public void addStaff(Staff staff) {
        staffList.add(staff);
    }

    public void addTable(Table table) {
        tables.add(table);
    }

    public void takeOrder(int dishIndex) {
        if (dishIndex > 0 && dishIndex <= menu.getDishes().size()) {
            String dish = menu.getDishes().get(dishIndex -1);
            System.out.println("Order received for " + dish);
            kitchen.cook(dish);
            System.out.println(dish + " is ready to serve!");
        } else {
            System.out.println("Invalid dish number");
        }
    }
}
