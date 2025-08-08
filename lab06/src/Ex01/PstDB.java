package Ex01;

import java.util.ArrayList;

public class PstDB implements DBInterface{
    private DBInterface DBAdapter;
    private SweetAdapter sweetAdapter;
    private PetAdapter petAdapter;

    public PstDB() {
        this.sweetAdapter = new SweetAdapter();
        this.petAdapter = new PetAdapter();
    }

    @Override
    public void adicionarEmpregado(Empregado empregado) {
        sweetAdapter.adicionarEmpregado(empregado);
        petAdapter.adicionarEmpregado(empregado);
    }

    @Override
    public void removerEmpregado(int num_id) {
        sweetAdapter.removerEmpregado(num_id);
        petAdapter.removerEmpregado(num_id);
    }

    @Override
    public boolean existeEmpregado(int num_id) {
        return sweetAdapter.existeEmpregado(num_id) || petAdapter.existeEmpregado(num_id);
    }

    @Override
    public ArrayList<Employee> listEmployees() {
        ArrayList<Employee> employees = new ArrayList<>();
        employees.addAll(sweetAdapter.listEmployees());
        employees.addAll(petAdapter.listEmployees());
        return employees;
    }
}
