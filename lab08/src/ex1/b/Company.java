package ex1.b;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

class 	Company {

public static ex1.a.User user;
private List<Employee> emps = new ArrayList<>();

	public void admitEmployee(Person employee, double salary) {
		if (user == ex1.a.User.COMPANY) {
			emps.add(new Employee(employee.getName(), salary));
		}
	}
	
	public void paySalaries(int month) {
		for (Employee e : emps) {
			e.deposit(month);
		}
	}

	public List<Employee> employees() {
		return Collections.unmodifiableList(emps);
	}
}