public abstract class Product {
    private  final String ID;
    private  final String ProductName;
    private  final double price;
 public Product(String ID, String ProductName, double price){
    this.ID=ID;
    this.ProductName=ProductName;
    this.price=price;
 }
 public String getID(){
    return ID;

 }
 public String getProductName(){
    return ProductName;
 }
 public double getPrice(){
    return price;
 }
 public abstract double calculatePrice();
 public abstract String getDetails();
 public abstract boolean needsShipping();

 
 


}
