public class DigitalDelivery implements DeliveryMethod {
    private String email;
    public DigitalDelivery(String email){
        this.email=email;
    }
    @Override
    public double calculateFee(){
        
        return 0;
    }
    @Override
    public String getDescription(){
    
       return "Download Link sent to " + email;
    }
    

    
}
