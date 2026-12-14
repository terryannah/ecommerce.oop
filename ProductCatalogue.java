import java.util.ArrayList;

public class ProductCatalogue {
    private ArrayList<Product> products = new ArrayList<>();

    public void addProduct(Product product) {
        products.add(product);
    }

    public void showProduct() {
        for ( Product item : products) {
            System.out.println(item.getDetails());
        }
    }
    



}

