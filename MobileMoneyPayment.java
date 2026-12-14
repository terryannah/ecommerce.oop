public  class MobileMoneyPayment implements PaymentMethod {
    private final String phoneNumber;
    public MobileMoneyPayment(String phoneNumber){
        this.phoneNumber=phoneNumber;
    }
    @Override
    public boolean pay(double amount){
        if(amount>0){
            System.out.println( phoneNumber+" Paid "+amount+" by mobile money");
            return true;
        }
        else{
            System.out.println("Payment Declined");
            return false;
        }
    }
    
    
}
