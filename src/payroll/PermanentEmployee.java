package payroll;

public class PermanentEmployee extends Employee{
  private long baseSalary;
  private long allowance;

  public PermanentEmployee(String name, long baseSalary, long allowance) {
    super(name);
    if(baseSalary < 0) throw new IllegalArgumentException("Base Salary cannot negative");
    if(allowance < 0) throw new IllegalArgumentException("Allowance cannot negative");
    this.baseSalary = baseSalary;
    this.allowance = allowance;
  }

  @Override
  long calculateSalary() {
    return baseSalary + allowance;
  }
}
