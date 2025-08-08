package Ex01;

import java.util.Date;

public class Manager extends EmpDecorator{
    public Manager(EmployeeInterface employee) {
        super(employee);
    }

    public void manage() {
        System.out.println("Manages Manage");
    }

    public void work() {
        employee.work();
    }

    public void start(Date date) {
        employee.start(date);
    }

    public void terminate(Date date) {
        employee.terminate(date);
        manage();
    }
}
