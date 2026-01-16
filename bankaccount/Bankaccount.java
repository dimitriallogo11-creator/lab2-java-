package Bankaccount;
public class Bankaccount {
//  Instance variables
  private String accountHolder;
  private double accountNumber;
  private double balance ;
  
  
//  contructor initialize account details
  
  public Bankaccount(String accountholder , double balance , double accountNumber){
      this.accountHolder =  accountHolder;
      this.balance = balance  ;
      this.accountNumber = accountNumber;
      
  }
  
  // Getter for accountHolder ( information Hiding )
  public String accountHolder (){
      return accountHolder;
  }
  
  // Getter for balance 
  public double getbalance(){
      return balance;
  }
      // Method to deposit money 
  public void deposit (double amount){
      if (amount > 0){
          balance += amount;
          System.out.println("Deposit: $"+ amount);
          
      }else{
          System.out.println("invalid the deposit amount");
      }
      
  }
      
      // Method to withdraw money 
      
  /**
   *
   * @param amount
   */
  public  void withdraw(double amount) {
          if ( amount <= balance && amount > 0){
              balance -= amount ;
              System.out.println( "Withdrew:$" + amount);
              
              
          }else if ( amount <= 0){
              System.out.println("invalid withdraw money ");
              
                  
                  } else{
              System.out.println("insufficient funds");
          }
          
      }
      // Method to print account  information 
      public void printAccountDetails(){
          System.out.println("AccountHolder" + accountHolder);
          System.out.println("AccountNumber" + accountNumber);
          System.out.println("Current balance: $" + balance );
          
          
      }
}

