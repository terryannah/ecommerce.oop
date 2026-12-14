public class HomeDelivery  implements DeliveryMethod{
    private String address;
    public HomeDelivery(String address){
        this.address=address;
    }
    @Override
    public double calculateFee(){
        
        return 1500;
    }
    @Override
    public String getDescription(){
    
       return "Home delivery to "+ address;
    }
}
