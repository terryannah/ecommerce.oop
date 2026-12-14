public class PickupStation implements DeliveryMethod {
    private String stationName;
        public PickupStation(String stationName){
        this.stationName=stationName;
    }
    @Override
    public double calculateFee(){
        
        return 500;
    }
    @Override
    public String getDescription(){
    
       return "Pick package at "+ stationName;
    }

    
}
