package Ex01;

import java.util.Date;

public class Employee implements EmployeeInterface{
    String name;
    int number;
    Date startDate;
    Date terminateDate;


    public Employee (String name, int number) {
        this.name = name;
        this.number = number;
    }

    @Override
    public void start(Date date) {
        this.startDate = date;
        System.out.println(getName() + "começou a trabalhar em: " + date);
    }

    @Override
    public void work() {
        System.out.println("Employee: " + getName() +", " + getNumber() + "está atualmente a trabalhar");
    }

    @Override
    public void terminate(Date date) {
        this.terminateDate = date;
        System.out.println("Employee: " + getName() +", " + getNumber() + "terminou de trabalhar em: " + date);
    }


    public Date getTerminateDate() {
        return terminateDate;
    }

    public Date getStartDate() {
        return startDate;
    }

    public int getNumber() {
        return number;
    }

    public String getName() {
        return name;
    }
}

