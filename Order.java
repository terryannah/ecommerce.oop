public class Order {
    private Customer customer;
    private ShoppingCart cart;
    private DiscountPolicy discountPolicy;
    private DeliveryMethod deliveryMethod;
    private PaymentMethod paymentMethod;
   public Order(Customer customer,ShoppingCart cart,DiscountPolicy discountPolicy,DeliveryMethod deliveryMethod,PaymentMethod paymentMethod){
    this.customer=customer;
    this.cart=cart;
    this.discountPolicy=discountPolicy;
    this.deliveryMethod=deliveryMethod;
    this.paymentMethod=paymentMethod;
   }
   public double getSubTotal() {
    return cart.getTotal();
}
   public double getDiscount(){
    return discountPolicy.calculateDiscount(getSubTotal());
   }
   public double getFee(){
    return deliveryMethod.calculateFee();
   }
   public double getFinalTotal(){
    return getSubTotal() - getDiscount()+ getFee();
   }
   public boolean checkout(){

    if (cart.isEmpty()) {
        System.out.println("Cart is empty");
        return false;
    }
    return paymentMethod.pay(getFinalTotal());
    }
    public void printReceipt(){
        System.out.println("------Receipt------");
        System.out.println("Customer: "+ customer.getName());
        cart.showCart();
        System.out.println("Delivery method: "+ deliveryMethod.getDescription());
        System.out.println("Subtotal: " +getSubTotal());
        System.out.println("Delivery Fee: " +getFee());
        System.err.println("Discount: "+getDiscount());
        System.out.println("Total: " + getFinalTotal());
    }
   }


