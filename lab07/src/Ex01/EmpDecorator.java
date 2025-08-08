package Ex01;

import java.util.Date;

public abstract class EmpDecorator implements EmployeeInterface {

    protected EmployeeInterface employee;

    protected EmpDecorator(EmployeeInterface employee) {
        this.employee = employee;
    }

    public void work() {
        employee.work();
    }

    public void start(Date date) {
        employee.start(date);
    }

    public void terminate(Date date) {
        employee.terminate(date);
    }

}
