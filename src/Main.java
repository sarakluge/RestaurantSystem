import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        boolean runMainMenu = true;

        //Create default menu
        Menu menu = new Menu();
        menu.addDish("Pizza", 10);
        menu.addDish("Pasta", 8);
        menu.addDish("Hamburger", 9);
        menu.addDish("Sushi", 10);

        Kitchen kitchen = new Kitchen();
        Restaurant restaurant = new Restaurant(menu, kitchen);

        //create default staff
        Staff chef = new Staff("Anna", "Chef");
        Staff waiter = new Staff("Anders", "Waiter");
        restaurant.addStaff(chef);
        restaurant.addStaff(waiter);

        restaurant.addTable(new Table(1));
        restaurant.addTable(new Table(2));
        restaurant.addTable(new Table(3));
        restaurant.addTable(new Table(4));

        while (runMainMenu) {
            System.out.println("\n===MAIN MENU===");
            System.out.println("1. Open Restaurant");
            System.out.println("2. Show menu");
            System.out.println("3. Order food");
            System.out.println("4. Add dish to menu");
            System.out.println("5. Add staff");
            System.out.println("6. Show staff");
            System.out.println("7. Show all tables");
            System.out.println("8. Book a table");
            System.out.println("9. Free a table");
            System.out.println("10. Close restaurant");
            System.out.println("0. Close program");
            System.out.println("Type your choice: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1 -> restaurant.open();
                case 2 -> showRestaurantMenu(restaurant);
                case 3 -> orderFoodFromUserInput(scanner, restaurant);
                case 4 -> addDishToMenuFromUserInput(scanner, menu);
                case 5 -> addStaffFromUserInput(scanner, restaurant);
                case 6 -> showStaffList(restaurant);
                case 7 -> showTables(restaurant);
                case 8 -> bookTableFromUserInput(scanner, restaurant);
                case 9 -> freeTableFromUserInput(scanner, restaurant);
                case 10 -> restaurant.close();
                case 0 -> runMainMenu = false;
                default -> System.out.println("Alternative is missing");
            }
        }
    }

    private static void showRestaurantMenu(Restaurant restaurant) {
        restaurant.getMenu().showMenu();
    }

    private static void orderFoodFromUserInput(Scanner scanner, Restaurant restaurant) {
        if(!restaurant.isOpen()) {
            System.out.println("The restaurant is closed. Open it first!");
        } else {
            showRestaurantMenu(restaurant);

            System.out.println("Choose dish number: ");
            int dishIndex = scanner.nextInt();

            restaurant.takeOrder(dishIndex);
        }
    }

    private static void addDishToMenuFromUserInput(Scanner scanner, Menu menu) {
        System.out.println("Dish name: ");
        String dishName = scanner.nextLine();

        System.out.println("Dish price: ");
        int dishPrice = scanner.nextInt();
        scanner.nextLine() ;

        menu.addDish(dishName, dishPrice);
        System.out.println("New dish added: " + dishName + " ($" + dishPrice + ")");
    }

    private static void addStaffFromUserInput(Scanner scanner, Restaurant restaurant) {
        System.out.println("Staff name: ");
        String staffName = scanner.nextLine();

        System.out.println("Staff role: ");
        String staffRole = scanner.nextLine();

        Staff newStaff = new Staff(staffName, staffRole);

        restaurant.addStaff(newStaff);

        System.out.println("New staff added: " + staffName + " (" + staffRole + ")");
    }

    private static void showStaffList(Restaurant restaurant) {
        System.out.println("\n=== Staff members ===");
        for (Staff staff : restaurant.getStaffList()) {
            System.out.println("- " + staff.getName() + " (" + staff.getRole() + ")");
        }
    }

    private static void showTables(Restaurant restaurant) {
        System.out.println("\n=== Tables ===");
        for (Table table : restaurant.getTables()) {
            if (table.isBooked()) {
                System.out.println("Table " + table.getNumber() + " - BOOKED by " + table.getBookedBy());
            } else {
                System.out.println("Table " + table.getNumber() + " - FREE");
            }
        }
    }

    private static void bookTableFromUserInput(Scanner scanner, Restaurant restaurant) {
        showTables(restaurant);
        System.out.println("Choose table number to book: ");
        int tableNumber = scanner.nextInt();
        scanner.nextLine();

        System.out.println("Guest name: ");
        String guestName = scanner.nextLine();

        for (Table table : restaurant.getTables()) {
            if (table.getNumber() == tableNumber) {
                table.bookTable(guestName);
                return;
            }
        }
        System.out.println("No table with that number.");
    }

    private static void freeTableFromUserInput(Scanner scanner, Restaurant restaurant) {
        showTables(restaurant);
        System.out.println("Choose table number to free: ");
        int tableNumber = scanner.nextInt();
        scanner.nextLine();

        for (Table table : restaurant.getTables()) {
            if (table.getNumber() == tableNumber) {
                table.freeTable();
                return;
            }
        }
        System.out.println("No table with that number.");
    }
}