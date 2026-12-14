public class NoDiscount implements DiscountPolicy{
    @Override
    public double calculateDiscount(double amount){
        return 0;
    }
}
