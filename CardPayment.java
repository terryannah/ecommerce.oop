public class CardPayment implements PaymentMethod{
    private final String cardHolder;
    public CardPayment(String cardHolder){
        this.cardHolder=cardHolder;
    }
    @Override
    public boolean pay(double amount){
        if(amount>0){
            System.out.println( cardHolder+" Paid "+amount+" by card");
            return true;
        }
        else{
            System.out.println("Payment Declined");
            return false;
        }
    }
    

    
}
