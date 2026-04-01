package ra.business;

import ra.entity.Employee;

import java.util.ArrayList;
import java.util.List;

public interface EmployeeBusinessFactory {
    List<Employee> instance = new ArrayList<>();
}
