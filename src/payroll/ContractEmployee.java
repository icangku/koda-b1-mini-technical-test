package payroll;

public class ContractEmployee extends Employee{
	private int workingHours;
  private long hourlyRate;

  public ContractEmployee(String name, int workingHours, long hourlyRate) {
    super(name);
    if(workingHours < 0) throw new IllegalArgumentException("Working Hours cannot negative");
    if(hourlyRate < 0) throw new IllegalArgumentException("Hourly Rate cannot negative");
    this.workingHours = workingHours;
    this.hourlyRate = hourlyRate;
  }

  @Override
  long calculateSalary() {
    return this.workingHours * this.hourlyRate;
  }
}
