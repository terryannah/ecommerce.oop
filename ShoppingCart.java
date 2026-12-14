import java.util.ArrayList;

public class ShoppingCart {
    private ArrayList<CartItem> items = new ArrayList<>();

    public void addProduct(Product product, int quantity) {
      CartItem item=new CartItem(product, quantity);
     items.add(item);
    }
    public double getTotal() {
    double total = 0;
    for (CartItem  item : items) {
        total = total + item.getSubTotal();
    }
    return total;
}
    public boolean isEmpty() {
    return items.isEmpty();
}
    public void showCart() {
    for (CartItem item : items) {
        System.out.println( "Product: "+ item.getProduct().getProductName()+ ", Quantity : "+ item.getQuantity()+", Subtotal: "+item.getSubTotal());
    }
}



}


