package Ex01;

import java.util.Date;

public class TeamMember extends EmpDecorator {

    public TeamMember(EmployeeInterface employee) {
        super(employee);
    }

    public void colaborate() {
        System.out.println("Colaboradores TeamMember");
    }

    public void work() {
        employee.work();
    }

    public void start(Date date) {
        employee.start(date);
    }

    public void terminate(Date date) {
        employee.terminate(date);
        colaborate();
    }

}
