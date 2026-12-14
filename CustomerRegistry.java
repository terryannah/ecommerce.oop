import java.util.ArrayList;
public class CustomerRegistry{
    private  ArrayList<Customer>customers = new ArrayList<>();
        public void addCustomer(Customer customer) {
        customers.add(customer);
    }

    public void showCustomer() {
        for ( Customer customer : customers) {
            System.out.println(customer.getDetails());
        }
    }
    public Customer findCustomer(String CustomerId ) {
    for (Customer b : customers) {
        if (b.getCustomerId().equals(CustomerId)) {
            return b;
        }
    }
    return null;
}
}
