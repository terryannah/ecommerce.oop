public class Customer {
    private String Name;
    private String CustomerId;
    private String email;
    private String contact;
  public Customer(String Name,String CustomerId,String email,String contact){
    this.Name=Name;
    this.CustomerId=CustomerId;
    this.email=email;
    this.contact=contact;
  }
  public String getName(){
    return Name;
  }
  public String getCustomerId(){
    return CustomerId;
  }
  public String getEmail(){
    return email;
  }
  public String getContact(){
    return contact;
  }
  public String getDetails(){
    return "Customer Name:" + Name +",Customer ID: "+ CustomerId +", Email:"+email+"Customer contact" +contact;
  }


}
