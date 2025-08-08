package Ex01;
import java.util.List;
import java.util.ArrayList;

public class Registos {
    // Data elements
    private ArrayList<Empregado> empregados; // Stores the employees
    public Registos() {
        empregados = new ArrayList<>();
    }
    public void insere(Empregado emp) {
        // Code to insert employee
        if (empregados.contains(emp)) {
            System.out.println("Empregado: " + emp.nome() + " já existe");
        } else {
            System.out.println("A adicionar empregado " + emp.nome());
            empregados.add(emp);
        }
    }
    public void remove(int codigo) {
        // Code to remove employee
        for (Empregado empregado : empregados) {
            if (empregado.codigo() == codigo) {
                System.out.println("Empregado: " + empregado.nome() + " foi removido");
            } else {
                System.out.println("Empregado com código: " + codigo + " não foi encontrado");
            }
        }
    }
    public boolean isEmpregado(int codigo) {
        // Code to find employee
        for (Empregado empregado : empregados) {
            if (empregado.codigo() == codigo) {
                System.out.println("Empregado: " + empregado.nome() + " foi encontrado");
                return true;
            }
        }
        System.out.println("Empregado: " + codigo + " não foi encontrado");
        return false;
    }
    public List<Empregado> listaDeEmpregados() {
        // Code to retrieve collection
        return empregados;
    }
}
