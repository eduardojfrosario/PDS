package Ex01;
import java.util.Vector;

public class Database {
    private Vector<Employee> employees; // Stores the employees
    public Database() {
        employees = new Vector<>();
    }
    public boolean addEmployee(Employee employee) {
        // Code to add employee
        if (employees.contains(employee)) {
            System.out.println("Employee: " + employee.getName() + " já existe na base de dados");
            return false;
        } else {
            System.out.println("A adicionar employee " + employee.getName() + " à base de dados");
            employees.add(employee);
            return true;
        }
    }
    public void deleteEmployee(long emp_num) {
        // Code to delete employee
        for (Employee employee : employees) {
            if (employee.getEmpNum() == emp_num) {
                employees.remove(employee);
                System.out.println("Employee: " + employee.getName() + " foi removido da base de dados");
            } else {
                System.out.println("Employee: " + employee.getName() + " não foi encontrado");
            }
        }
    }
    public Employee[] getAllEmployees() {
        // Code to retrieve collection
        Employee[] ArrayEmployee = new Employee[employees.size()];
        return employees.toArray(ArrayEmployee);
    }
}
