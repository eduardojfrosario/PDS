package Ex01;

import java.util.ArrayList;

public class PetAdapter implements DBInterface{
    private Registos registos;

    public PetAdapter() {
        this.registos = new Registos();
    }

    @Override
    public void adicionarEmpregado(Empregado empregado) {
        registos.insere(empregado);
    }

    @Override
    public void removerEmpregado(int num_id) {
        registos.remove(num_id);
    }

    @Override
    public boolean existeEmpregado(int num_id) {
        return registos.isEmpregado(num_id);
    }

    @Override
    public ArrayList<Employee> listEmployees() {
        ArrayList<Employee> employees = new ArrayList<>();
        for (Empregado empregado : registos.listaDeEmpregados()) {
            employees.add(new Employee(empregado.nome(), empregado.codigo(), empregado.salario()));
        }
        return employees;
    }
}
