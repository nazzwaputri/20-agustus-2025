public class SavingsAccount {
    public double balance;
    public double interestRate;
    public String name; 

    public void deposit (int x){
        balance += x;

    }//end method deposit

    public double calcInterest(){
        return balance *interestRate;
    }
    public void displayCustomer (){
        System.out.println("Customer: "+ name);
        System.out.println("Balance: "+ balance);
        System.out.println("Rate: "+ interestRate);

    }//end method displaycustomer 
}//end class SavingsAccount 
   