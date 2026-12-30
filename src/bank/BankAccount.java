package bank;

public class BankAccount {
  private long balance;

  public BankAccount(long balance){
    if (balance < 0) throw new IllegalArgumentException("Balance cannot negative");
    this.balance = balance;
  }

  public boolean deposit(long amount){
    if (amount < 0) return false;
    this.balance += amount;
    return true;
  }

  public boolean withdraw(long amount){
//    if(amount < 0) throw new IllegalArgumentException("Amount cannot be negative");
//    if(amount > this.balance) throw new IllegalArgumentException("Exceed the balance");
    if(amount < 0) return false;
    if(amount > this.balance) return false;
    this.balance -= amount;
    return true;
  }

  public long getBalance(){
    return this.balance;
  }
}
