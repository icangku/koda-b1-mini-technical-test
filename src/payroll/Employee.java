package payroll;

public abstract class Employee {
  String name;
  abstract long calculateSalary();

  public Employee(String name){
    this.name = name;
  }
}
