package Ex01;

import java.util.Date;

public class Client {
    public static void main(String[] args) {
        // Create an Employee
        EmployeeInterface emp = new Employee("Taças", 100);

        // Decorate the Employee with TeamMember
        emp = new TeamMember(emp);
        emp.start(new Date(2021 - 1900, 0, 1)); // Date(year - 1900, month - 1, day)
        emp.work();
        emp.terminate(new Date(2023 - 1900, 11, 31)); // Date(year - 1900, month - 1, day)

        // Decorate the Employee with TeamLeader
        emp = new TeamLeader(emp);
        emp.start(new Date(2021 - 1900, 0, 1)); // Date(year - 1900, month - 1, day)
        emp.work();
        emp.terminate(new Date(2023 - 1900, 11, 31)); // Date(year - 1900, month - 1, day)

        // Decorate the Employee with Manager
        emp = new Manager(emp);
        emp.start(new Date(2021 - 1900, 0, 1)); // Date(year - 1900, month - 1, day)
        emp.work();
        emp.terminate(new Date(2023 - 1900, 11, 31)); // Date(year - 1900, month - 1, day)
    }
}

