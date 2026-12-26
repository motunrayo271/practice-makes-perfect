public class BankAccount{

  String accountName;
  String accountNumber;
  double accountbal;


public void deposit(double amount){
  accountbal += amount;
  System.out.println("you have suceessfully deposited " + amount);
  System.out.println(accountbal);
  }
 

public void withdrawal(double amount){
  
  if(amount > accountbal){
      System.out.println("Insufficient balance");

    }
    else{
      accountbal -= amount;
      System.out.println(amount + " withdrawal successful");
    }

  }


public void checkBalance(){
  
  System.out.println(accountbal);  
  }


public void displayAccountDetails(){

  System.out.println("Account Details: \n");
  System.out.println("accountName: " + accountName);
  System.out.println("accountNumber: " + accountNumber);
  System.out.println("accountbal: " + accountbal);


  }

}
