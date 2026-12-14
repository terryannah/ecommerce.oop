public class PercentageDiscount implements DiscountPolicy {
    private double percentage;
    public PercentageDiscount(double percentage){
        this.percentage=percentage;
    }
    @Override
    public double calculateDiscount(double amount){
        return amount*percentage/100;
    }
}

