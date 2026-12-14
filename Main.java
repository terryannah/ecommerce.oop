public class Main {
    public static void main(String[] args) {
        PhysicalProduct p=new PhysicalProduct( "LP001", "laptop",30000.00,10.00,50);
            System.out.println( p.getDetails());
            System.out.println(p.calculatePrice());
        DigitalProduct s=new DigitalProduct("e004", "How Europe Killed Africa", 5000.00,3,"downloadlink");
          System.out.println(s.getDetails());
          System.out.println(s.calculatePrice());
        SubscriptionProduct n=new SubscriptionProduct("s905", "Netflix", 2000, 6);
          System.out.println(n.getDetails());
          System.out.println(n.calculatePrice());
        Customer c=new Customer("Tatiana","c004" , "tatiana@gmail.com", "0702886679");
          System.out.println(c.getDetails());
        ProductCatalogue catalogue = new ProductCatalogue();
          catalogue.addProduct(p);
          catalogue.addProduct(s);
          catalogue.addProduct(n);
        catalogue.showProduct(); 
        ShoppingCart cart = new ShoppingCart();
         cart.addProduct(p, 2);
         cart.addProduct(n, 1);
        System.out.println(cart.getTotal());
        cart.showCart();
       System.out.println(cart.isEmpty());
    
    CustomerRegistry registry = new CustomerRegistry();
    registry.addCustomer(c);
    Customer found = registry.findCustomer("c004");
    System.out.println(found.getDetails());
    DiscountPolicy d1 = new NoDiscount();
    DiscountPolicy d2 = new PercentageDiscount(10);
    System.out.println(d1.calculateDiscount(60000));
    System.out.println(d2.calculateDiscount(60000));
    PaymentMethod m1 = new CardPayment("Tatiana");
    PaymentMethod m2 = new MobileMoneyPayment("0702886679");
    System.out.println(m1.pay(60000));
    System.out.println(m2.pay(0));
    DeliveryMethod dm1 = new HomeDelivery("Nairobi");
    DeliveryMethod dm2 = new DigitalDelivery("tatiana@gmail.com");
    System.out.println(dm1.getDescription() + " costs " + dm1.calculateFee());
    System.out.println(dm2.getDescription() + " costs " + dm2.calculateFee());
    
    Order order = new Order(c,cart,d2,dm1,m1);
System.out.println(order.checkout());
order.printReceipt();
ShoppingCart emptyShoppingCart=new ShoppingCart();
Order order2=new Order(c, emptyShoppingCart, d2, dm2, m2);
System.out.println(order2.checkout());

}
}