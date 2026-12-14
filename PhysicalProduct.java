public class PhysicalProduct extends Product {
    private double weight;
    private int stock;
    public PhysicalProduct(String ID,String ProductName,double price,double weight,int stock){
        super( ID,ProductName,price);
        this.weight=weight;
        this.stock=stock;
    }
    @Override
     public  double calculatePrice(){
        if(weight>10) {
           return getPrice()+5000;
        }
        return getPrice();
     }
     @Override
     public String getDetails(){
        return "Product Name :"+ getProductName() + ", Product ID"+getID() + ", Price :"+getPrice() +", Weight:" + weight +", Stock:"+stock;
     }
     @Override
     public boolean needsShipping(){
        return true ;
     }
     

}
