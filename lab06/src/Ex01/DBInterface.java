package Ex01;
import java.util.ArrayList;

public interface DBInterface {
    public void adicionarEmpregado(Empregado empregado);
    public void removerEmpregado(int num_id);
    public boolean existeEmpregado(int num_id);
    public ArrayList<Employee> listEmployees();
}
