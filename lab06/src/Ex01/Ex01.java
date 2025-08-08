package Ex01;

public class Ex01 {
    public static void main(String[] args) {
        Empregado emp1 = new Empregado("Dinis", "Pombal", 100, 3200);
        Empregado emp2 = new Empregado("Eduardo", "Taças", 101, 2500);
        Empregado emp3 = new Empregado("Rafael", "Torrinhas", 102, 2700);

        Registos registos = new Registos();
        registos.insere(emp1);
        registos.insere(emp2);
        registos.insere(emp3);

        System.out.println("Lista de empregados:\n");
        for (Empregado empregado : registos.listaDeEmpregados()) {
            System.out.println("Empregado 1: " + empregado.nome() + empregado.apelido() + empregado.codigo() + empregado.salario());
        }

        //remover empregado
        System.out.println("Remover empregado com codigo 102");
        registos.remove(102);

        // nova lista com o 102 removido
        System.out.println("Lista de empregados atualizada:\n");
        for (Empregado empregado : registos.listaDeEmpregados()) {
            System.out.println("Empregado 1: " + empregado.nome() + empregado.apelido() + empregado.codigo() + empregado.salario());
        }


        //ver se empregado existe
        System.out.println("Empregado código 101 existe? " + registos.isEmpregado(101));
        System.out.println("Empregado código 109 existe? " + registos.isEmpregado(109));


        //----------------------------------------------------------------------------------------------------------------------------------------------//

        Database data_base = new Database();
        Employee employee1 = new Employee("Planta", 200, 1000);
        Employee employee2 = new Employee("Daisy", 201, 1000);
        Employee employee3 = new Employee("Xang", 202, 1000);

        data_base.addEmployee(employee1);
        data_base.addEmployee(employee2);
        data_base.addEmployee(employee3);

        System.out.println("Lista de empregados atualizada:");
        for (Employee emp : data_base.getAllEmployees()) {
            System.out.println(emp.getName() + " " + emp.getEmpNum() + " " + emp.getSalary());
        }

        data_base.deleteEmployee(3);
        System.out.println("Lista de empregados:");
        for (Employee emp : data_base.getAllEmployees()) {
            System.out.println(emp.getName() + " " + emp.getEmpNum() + " " + emp.getSalary());
        }

        // Agora testar com o adapter
        PstDB pstDB = new PstDB();
        pstDB.adicionarEmpregado(emp1);
        pstDB.adicionarEmpregado(emp2);
        pstDB.adicionarEmpregado(emp3);

        System.out.println("Lista de empregados no PstDB:");
        for (Employee empregado : pstDB.listEmployees()) {
            System.out.println(empregado.getName() + " " + empregado.getEmpNum() + " " + empregado.getSalary());
        }

        pstDB.removerEmpregado(102);
        System.out.println("Lista de empregados no PstDB após remover empregado com código 102:");
        for (Employee empregado : pstDB.listEmployees()) {
            System.out.println(empregado.getName() + " " + empregado.getEmpNum() + " " + empregado.getSalary());
        }

        System.out.println("Empregado código 101 existe no PstDB? " + pstDB.existeEmpregado(101));
        System.out.println("Empregado código 109 existe no PstDB? " + pstDB.existeEmpregado(109));



    }
}
