package payroll;

import java.util.ArrayList;
import java.util.List;

public class PayrollService {
  public long calculateTotalSalary(List<Employee> employees){
    long totalSalary = 0;
    for (int i = 0; i < employees.size(); i++) {
      totalSalary += employees.get(i).calculateSalary();
    }
    return totalSalary;
  }
}
