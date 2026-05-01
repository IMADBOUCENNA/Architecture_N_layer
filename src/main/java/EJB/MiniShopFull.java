package EJB;

import jakarta.ejb.Stateful;
import java.util.ArrayList;
import java.util.List;

@Stateful
public class MiniShopFull {

    private double total = 0;
    private List<String> products = new ArrayList<>();

    public void addProduct(String product, double price) {
        products.add(product + " = " + price + "$");
        total += price;
    }

    public List<String> getProducts() { return products; }

    public double getTotal() { return total; }

    public void reset() {
        total = 0;
        products.clear();
    }
}