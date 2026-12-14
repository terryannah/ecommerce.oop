public class DigitalProduct extends Product {
    private int fileSize;
    private String link;
    public DigitalProduct(String ID,String ProductName,double price,int fileSize,String link){
        super(ID,ProductName,price);
        this.fileSize=fileSize;
        this.link=link;
    }
        @Override
     public  double calculatePrice(){
        
        return getPrice();
     }
     @Override
     public String getDetails(){
        return "Product Name :"+ getProductName() +", Product ID"+getID()+ ", Price :"+getPrice()+", File Size :"+fileSize+", Download Link :"+link;
     }
     @Override
     public boolean needsShipping(){
        return false ;
     }
    
}
