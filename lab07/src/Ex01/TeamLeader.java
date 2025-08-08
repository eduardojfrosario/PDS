package Ex01;

import java.util.Date;

public class TeamLeader extends EmpDecorator {
    public TeamLeader(EmployeeInterface employee) {
        super(employee);
    }

    public void plan() {
        System.out.println("Planos TeamLeaders");
    }

    public void work() {
        employee.work();
    }

    public void start(Date date) {
        employee.start(date);
    }

    public void terminate(Date date) {
        employee.terminate(date);
        plan();
    }
}
