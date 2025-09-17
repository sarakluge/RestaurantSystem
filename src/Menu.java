import java.util.ArrayList;

public class Menu {
    private ArrayList<String> dishes = new ArrayList<>();
    private ArrayList<Integer> prices = new ArrayList<>();

    public ArrayList<String> getDishes() {
        return dishes;
    }

    public ArrayList<Integer> getPrices() {
        return prices;
    }

    public void addDish(String name, int price) {
        dishes.add(name);
        prices.add(price);
    }

    public void showMenu() {
        System.out.println("===MENU===");
        for (int i = 0; i < dishes.size(); i++) {
            System.out.println((i + 1) + ". " + dishes.get(i) + " - $" + prices.get(i));
        }
    }
}
