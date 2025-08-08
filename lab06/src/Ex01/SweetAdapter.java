package Ex01;

import java.util.ArrayList;

public class SweetAdapter implements DBInterface{

    private Database dataBase;

    public SweetAdapter() {
        this.dataBase = new Database();
    }

    @Override
    public void adicionarEmpregado(Empregado empregado) {
        Employee employee = new Employee(empregado.nome(), empregado.codigo(), empregado.salario());
        dataBase.addEmployee(employee);
    }

    @Override
    public void removerEmpregado(int num_id) {
        dataBase.deleteEmployee(num_id);
    }

    @Override
    public boolean existeEmpregado(int num_id) {
        for (Employee employee : dataBase.getAllEmployees()) {
            if (employee.getEmpNum() == num_id) {
                return true;
            }
        }
        return false;
    }

    @Override
    public ArrayList<Employee> listEmployees() {
        ArrayList<Employee> employees = new ArrayList<>();
        for (Employee employee : dataBase.getAllEmployees()) {
            employees.add(employee);
        }
        return employees;
    }
}
