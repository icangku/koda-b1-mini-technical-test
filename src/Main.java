import bank.BankAccount;
import cart.Product;
import cart.ShoppingCart;
import inventory.Inventory;
import inventory.OrderLine;
import payroll.ContractEmployee;
import payroll.Employee;
import payroll.PayrollService;
import payroll.PermanentEmployee;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
    // to see how IntelliJ IDEA suggests fixing it.

    // QUESTION 1
//    BankAccount account = new BankAccount(100000);
//    account.deposit(50000);
//    account.withdraw(30000);
//    System.out.println(account.getBalance());
//
//    BankAccount account2 = new BankAccount(100000);
//    System.out.println(account2.withdraw(150000));
//    System.out.println(account2.deposit(-50000));
//    System.out.println(account.getBalance());

    //QUESTION 2
//    List<Employee> employees = List.of(
//            new PermanentEmployee("Andi", 5000000, 500000),
//            new ContractEmployee("Budi", 120, 25000)
//    );
//    PayrollService service = new PayrollService();
//    System.out.println(service.calculateTotalSalary(employees));

    //QUESTION 3
//    Product keyboard = new Product(1, "Keyboard", 300000);
//    Product mouse = new Product(2, "Mouse", 150000);
//    ShoppingCart cart = new ShoppingCart();
//    cart.addItem(keyboard, 2);
//    cart.addItem(mouse, 1);
//    cart.addItem(keyboard, 1);
//    System.out.println(cart.getTotalPrice());
//    cart.removeItem(1);
//    System.out.println(cart.getTotalPrice());

    //QUESTION 4
  Inventory inventory = new Inventory(Map.of(1, 10, 2, 5, 3, 8));
  List<OrderLine> items = List.of(
          new OrderLine(1, 3), new OrderLine(2, 2)
//          new OrderLine(1, 3), new OrderLine(2, 10),
//          new OrderLine(1, 6), new OrderLine(1, 5)
  );

  System.out.println(inventory.processOrder(items));
}
