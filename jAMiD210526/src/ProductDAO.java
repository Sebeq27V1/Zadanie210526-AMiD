import java.util.ArrayList;
import java.util.List;

public class ProductDAO {

    private List<Product> products = new ArrayList<>();

    public void addProduct(Product product) {
        products.add(product);
    }

    public List<Product> getProducts() {
        return products;
    }

    public double getTotalValue() {
        double sum = 0;

        for(Product p : products) {
            sum += p.getPrice() * p.getQuantity();
        }

        return sum;
    }
}