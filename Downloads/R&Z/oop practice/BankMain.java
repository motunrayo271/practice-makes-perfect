public class BankMain{

  public static void main(String[] args){

  BankAccount account = new BankAccount();
  
    account.accountName = "Motunrayo Ruth Adekola";
    account.accountNumber = "97873402395";
    account.accountbal = 50_000;


    System.out.println(account.accountName);
    System.out.println(account.accountNumber);
    System.out.println(account.accountbal);

    account.deposit(2500);
    account.withdrawal(3000);
    account.checkBalance();
    account.displayAccountDetails();
  }
}
