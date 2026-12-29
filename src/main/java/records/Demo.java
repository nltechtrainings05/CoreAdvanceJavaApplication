package records;

import java.util.logging.Level;
import java.util.logging.Logger;

public class Demo {
    private static final Logger logger = Logger.getLogger(Demo.class.getName());
    static void main() {
        Employee employee = new Employee(1, "Kiran");
        System.out.println(employee.getId());
        logger.log(Level.INFO, employee.getName());

        EmployeeRecord employeeRecord = new EmployeeRecord(2, "Ajay");
        System.out.println(employeeRecord.id());
        System.out.println(employeeRecord.name());
    }
}
